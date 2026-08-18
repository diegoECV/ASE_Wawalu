import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { UserService } from '../../services/user.service';
import { User, Role } from '../../models/user.model';

@Component({
  selector: 'app-user-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './user-form.component.html',
  styleUrls: ['./user-form.component.css']
})
export class UserFormComponent implements OnInit {
  userForm: FormGroup;
  isEditMode = false;
  userId?: number;
  isLoading = false;
  isSaving = false;

  constructor(
    private fb: FormBuilder,
    private userService: UserService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.userForm = this.fb.group({
      name: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: [''],
      roleId: [null, Validators.required],
      isAdmin: [false],
      phone: [''],
      address: [''],
      isActive: [true]
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.userId = +idParam;
      this.loadUser(this.userId);
    } else {
      // Password required on create
      this.userForm.get('password')?.setValidators(Validators.required);
      this.userForm.get('password')?.updateValueAndValidity();
    }
  }

  loadUser(id: number): void {
    this.isLoading = true;
    this.userService.getUserById(id).subscribe({
      next: (user) => {
        this.userForm.patchValue({
          name: user.name,
          email: user.email,
          roleId: user.role?.id,
          isAdmin: user.isAdmin,
          phone: user.phone,
          address: user.address,
          isActive: user.isActive
        });
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading user', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/users']);
      }
    });
  }

  onSubmit(): void {
    if (this.userForm.invalid) {
      this.markFormGroupTouched(this.userForm);
      return;
    }

    this.isSaving = true;
    const formValues = this.userForm.value;
    
    // Convert roleId to Role object
    const userData: User = {
      name: formValues.name,
      email: formValues.email,
      role: { id: formValues.roleId, name: '' },
      isAdmin: formValues.isAdmin,
      phone: formValues.phone,
      address: formValues.address,
      isActive: formValues.isActive
    };

    if (formValues.password) {
      userData.password = formValues.password;
    }

    if (this.isEditMode && this.userId) {
      this.userService.updateUser(this.userId, userData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.userService.createUser(userData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/users']);
  }

  private handleError(error: any): void {
    console.error('Error saving user', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar el usuario.');
  }

  private markFormGroupTouched(formGroup: FormGroup) {
    Object.values(formGroup.controls).forEach(control => {
      control.markAsTouched();
    });
  }
}
