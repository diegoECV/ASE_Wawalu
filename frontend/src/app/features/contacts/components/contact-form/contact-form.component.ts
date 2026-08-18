import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { ContactService } from '../../services/contact.service';
import { Contact } from '../../models/contact.model';

@Component({
  selector: 'app-contact-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './contact-form.component.html',
  styleUrls: ['./contact-form.component.css']
})
export class ContactFormComponent implements OnInit {
  contactForm: FormGroup;
  isEditMode = false;
  contactId?: number;
  isLoading = false;
  isSaving = false;
  originalDate?: string;

  constructor(
    private fb: FormBuilder,
    private contactService: ContactService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.contactForm = this.fb.group({
      name: [{value: '', disabled: true}, Validators.required],
      email: [{value: '', disabled: true}, Validators.required],
      phone: [{value: '', disabled: true}],
      subject: [{value: '', disabled: true}],
      message: [{value: '', disabled: true}, Validators.required],
      
      // Campos editables por el admin
      typeId: [null],
      priorityId: [null],
      statusId: [1, Validators.required],
      assignedTo: [null],
      response: [''],
      respondedAt: ['']
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.contactId = +idParam;
      this.loadContact(this.contactId);
    } else {
      // Si se intenta crear uno nuevo (menos común), habilitar campos
      this.contactForm.get('name')?.enable();
      this.contactForm.get('email')?.enable();
      this.contactForm.get('phone')?.enable();
      this.contactForm.get('subject')?.enable();
      this.contactForm.get('message')?.enable();
    }
  }

  loadContact(id: number): void {
    this.isLoading = true;
    this.contactService.getContactById(id).subscribe({
      next: (contact) => {
        // Guardamos fecha original y seteamos
        this.originalDate = contact.createdAt ? new Date(contact.createdAt).toLocaleString() : '';
        this.contactForm.patchValue(contact);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading contact', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/contacts']);
      }
    });
  }

  onSubmit(): void {
    if (this.contactForm.invalid) {
      this.markFormGroupTouched(this.contactForm);
      return;
    }

    this.isSaving = true;
    // getRawValue() para incluir los campos disabled
    const contactData: Contact = this.contactForm.getRawValue();

    if (this.contactForm.get('response')?.value && !this.contactForm.get('respondedAt')?.value) {
      contactData.respondedAt = new Date().toISOString();
      contactData.statusId = 2; // Marcar como atendido/resuelto (asumiendo 2 es atendido)
    }

    if (this.isEditMode && this.contactId) {
      this.contactService.updateContact(this.contactId, contactData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.contactService.createContact(contactData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/contacts']);
  }

  private handleError(error: any): void {
    console.error('Error saving contact', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar el ticket de contacto.');
  }

  private markFormGroupTouched(formGroup: FormGroup) {
    Object.values(formGroup.controls).forEach(control => {
      control.markAsTouched();
      if ((control as any).controls) {
        this.markFormGroupTouched(control as FormGroup);
      }
    });
  }
}
