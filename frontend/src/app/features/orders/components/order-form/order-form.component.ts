import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { OrderService } from '../../services/order.service';
import { Order } from '../../models/order.model';

@Component({
  selector: 'app-order-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './order-form.component.html',
  styleUrls: ['./order-form.component.css']
})
export class OrderFormComponent implements OnInit {
  orderForm: FormGroup;
  isEditMode = false;
  orderId?: number;
  isLoading = false;
  isSaving = false;

  constructor(
    private fb: FormBuilder,
    private orderService: OrderService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.orderForm = this.fb.group({
      orderNumber: ['', [Validators.required, Validators.maxLength(20)]],
      userId: [null, [Validators.required, Validators.min(1)]],
      subtotal: [0, [Validators.required, Validators.min(0)]],
      taxAmount: [0, [Validators.min(0)]],
      shippingAmount: [0, [Validators.min(0)]],
      discountAmount: [0, [Validators.min(0)]],
      totalAmount: [0, [Validators.required, Validators.min(0)]],
      statusId: [1, [Validators.required]],
      paymentMethodId: [null],
      paymentStatusId: [1, [Validators.required]],
      shippingAddress: [''],
      billingAddress: [''],
      trackingNumber: ['', [Validators.maxLength(100)]],
      deliveryDate: [''],
      notes: ['']
    });
  }

  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.isEditMode = true;
      this.orderId = +idParam;
      this.loadOrder(this.orderId);
    }
  }

  loadOrder(id: number): void {
    this.isLoading = true;
    this.orderService.getOrderById(id).subscribe({
      next: (order) => {
        this.orderForm.patchValue(order);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Error loading order', err);
        this.isLoading = false;
        this.router.navigate(['/dashboard/orders']);
      }
    });
  }

  calculateTotal(): void {
    const sub = this.orderForm.get('subtotal')?.value || 0;
    const tax = this.orderForm.get('taxAmount')?.value || 0;
    const ship = this.orderForm.get('shippingAmount')?.value || 0;
    const disc = this.orderForm.get('discountAmount')?.value || 0;
    const total = sub + tax + ship - disc;
    this.orderForm.patchValue({ totalAmount: total > 0 ? total : 0 });
  }

  onSubmit(): void {
    if (this.orderForm.invalid) {
      this.markFormGroupTouched(this.orderForm);
      return;
    }

    this.isSaving = true;
    const orderData: Order = this.orderForm.value;

    if (this.isEditMode && this.orderId) {
      this.orderService.updateOrder(this.orderId, orderData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    } else {
      this.orderService.createOrder(orderData).subscribe({
        next: () => this.handleSuccess(),
        error: (err) => this.handleError(err)
      });
    }
  }

  private handleSuccess(): void {
    this.isSaving = false;
    this.router.navigate(['/dashboard/orders']);
  }

  private handleError(error: any): void {
    console.error('Error saving order', error);
    this.isSaving = false;
    alert('Ocurrió un error al guardar la orden.');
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
