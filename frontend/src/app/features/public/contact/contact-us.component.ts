import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ContactService } from '../../contacts/services/contact.service';
import { Contact } from '../../contacts/models/contact.model';

@Component({
  selector: 'app-contact-us',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './contact-us.component.html',
  styleUrls: ['./contact-us.component.css']
})
export class ContactUsComponent {
  contactForm: FormGroup;
  isSubmitting = false;
  isSuccess = false;
  isError = false;

  constructor(
    private fb: FormBuilder,
    private contactService: ContactService
  ) {
    this.contactForm = this.fb.group({
      name: ['', [Validators.required, Validators.maxLength(100)]],
      email: ['', [Validators.required, Validators.email, Validators.maxLength(100)]],
      phone: ['', [Validators.maxLength(20)]],
      subject: ['', [Validators.maxLength(200)]],
      message: ['', [Validators.required]],
      // Valores por defecto para tickets nuevos desde la web pública
      statusId: [1], // Pendiente
      priorityId: [2], // Media
      typeId: [1] // Consulta general
    });
  }

  onSubmit() {
    if (this.contactForm.invalid) {
      this.markFormGroupTouched(this.contactForm);
      return;
    }

    this.isSubmitting = true;
    this.isSuccess = false;
    this.isError = false;

    const contactData: Contact = this.contactForm.value;

    this.contactService.createContact(contactData).subscribe({
      next: () => {
        this.isSubmitting = false;
        this.isSuccess = true;
        this.contactForm.reset();
        
        // Esconder el mensaje de éxito después de 5 segundos
        setTimeout(() => {
          this.isSuccess = false;
        }, 5000);
      },
      error: (err) => {
        console.error('Error sending message', err);
        this.isSubmitting = false;
        this.isError = true;
      }
    });
  }

  private markFormGroupTouched(formGroup: FormGroup) {
    Object.values(formGroup.controls).forEach(control => {
      control.markAsTouched();
    });
  }
}
