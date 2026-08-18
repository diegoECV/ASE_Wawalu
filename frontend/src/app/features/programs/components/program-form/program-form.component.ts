import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { ProgramService } from '../../services/program.service';
import { Program } from '../../models/program.model';

@Component({
  selector: 'app-program-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './program-form.component.html',
  styleUrls: ['./program-form.component.css']
})
export class ProgramFormComponent implements OnInit {
  programForm: FormGroup;
  isEditMode = false;
  programId?: number;
  isLoading = false;
  isSaving = false;

  constructor(
    private fb: FormBuilder,
    private programService: ProgramService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.programForm = this.fb.group({
      name: ['', [Validators.required, Validators.maxLength(100)]],
      description: [''],
      ageRange: ['', [Validators.maxLength(50)]],
      capacity: [20, [Validators.min(1)]],
      price: [0, [Validators.min(0)]],
      durationMonths: [12, [Validators.min(1)]],
      schedule: ['', [Validators.maxLength(100)]],
      requirements: [''],
      active: [true]
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.programId = +idParam;
      this.loadProgram(this.programId);
    }
  }

  loadProgram(id: number): void {
    this.isLoading = true;
    this.programService.getProgramById(id).subscribe({
      next: (program) => {
        this.programForm.patchValue(program);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading program', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/programs']);
      }
    });
  }

  onSubmit(): void {
    if (this.programForm.invalid) {
      this.markFormGroupTouched(this.programForm);
      return;
    }

    this.isSaving = true;
    const programData: Program = this.programForm.value;

    if (this.isEditMode && this.programId) {
      this.programService.updateProgram(this.programId, programData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.programService.createProgram(programData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/programs']);
  }

  private handleError(error: any): void {
    console.error('Error saving program', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar el programa.');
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
