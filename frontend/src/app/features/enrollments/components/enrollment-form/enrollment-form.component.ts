import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { EnrollmentService } from '../../services/enrollment.service';
import { Enrollment } from '../../models/enrollment.model';

@Component({
  selector: 'app-enrollment-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './enrollment-form.component.html',
  styleUrls: ['./enrollment-form.component.css']
})
export class EnrollmentFormComponent implements OnInit {
  enrollmentForm: FormGroup;
  isEditMode = false;
  enrollmentId?: number;
  isLoading = false;
  isSaving = false;

  constructor(
    private fb: FormBuilder,
    private enrollmentService: EnrollmentService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.enrollmentForm = this.fb.group({
      studentId: [null, [Validators.required, Validators.min(1)]],
      programId: [null, [Validators.required, Validators.min(1)]],
      academicYear: [new Date().getFullYear(), [Validators.required, Validators.min(2020)]],
      statusId: [1, [Validators.required]],
      enrollmentDate: [''],
      approvalDate: [''],
      rejectionReason: [''],
      monthlyFee: [0, [Validators.min(0)]],
      discountPercentage: [0, [Validators.min(0), Validators.max(100)]],
      notes: ['']
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.enrollmentId = +idParam;
      this.loadEnrollment(this.enrollmentId);
    }
  }

  loadEnrollment(id: number): void {
    this.isLoading = true;
    this.enrollmentService.getEnrollmentById(id).subscribe({
      next: (enrollment) => {
        this.enrollmentForm.patchValue(enrollment);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading enrollment', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/enrollments']);
      }
    });
  }

  onSubmit(): void {
    if (this.enrollmentForm.invalid) {
      this.markFormGroupTouched(this.enrollmentForm);
      return;
    }

    this.isSaving = true;
    const enrollmentData: Enrollment = this.enrollmentForm.value;

    if (this.isEditMode && this.enrollmentId) {
      this.enrollmentService.updateEnrollment(this.enrollmentId, enrollmentData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.enrollmentService.createEnrollment(enrollmentData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/enrollments']);
  }

  private handleError(error: any): void {
    console.error('Error saving enrollment', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar la matrícula.');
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
