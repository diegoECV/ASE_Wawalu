import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { ParentService } from '../../services/parent.service';
import { Parent } from '../../models/parent.model';

@Component({
  selector: 'app-parent-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './parent-form.component.html',
  styleUrls: ['./parent-form.component.css']
})
export class ParentFormComponent implements OnInit {
  parentForm: FormGroup;
  isEditMode = false;
  parentId?: number;
  isLoading = false;
  isSaving = false;

  constructor(
    private fb: FormBuilder,
    private parentService: ParentService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.parentForm = this.fb.group({
      userId: [null, [Validators.required, Validators.min(1)]],
      dni: ['', [Validators.required, Validators.maxLength(8)]],
      occupation: ['', [Validators.maxLength(100)]],
      workplace: ['', [Validators.maxLength(200)]],
      relationshipId: [1, [Validators.required]],
      emergencyContact: ['', [Validators.maxLength(100)]],
      emergencyPhone: ['', [Validators.maxLength(20)]],
      notes: ['']
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.parentId = +idParam;
      this.loadParent(this.parentId);
    }
  }

  loadParent(id: number): void {
    this.isLoading = true;
    this.parentService.getParentById(id).subscribe({
      next: (parent) => {
        this.parentForm.patchValue(parent);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading parent', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/parents']);
      }
    });
  }

  onSubmit(): void {
    if (this.parentForm.invalid) {
      this.markFormGroupTouched(this.parentForm);
      return;
    }

    this.isSaving = true;
    const parentData: Parent = this.parentForm.value;

    if (this.isEditMode && this.parentId) {
      this.parentService.updateParent(this.parentId, parentData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.parentService.createParent(parentData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/parents']);
  }

  private handleError(error: any): void {
    console.error('Error saving parent', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar el apoderado.');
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
