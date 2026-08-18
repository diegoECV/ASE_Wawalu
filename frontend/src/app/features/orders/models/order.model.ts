export interface Order {
  id?: number;
  orderNumber: string;
  userId: number;
  subtotal: number;
  taxAmount?: number;
  shippingAmount?: number;
  discountAmount?: number;
  totalAmount: number;
  statusId: number;
  paymentMethodId?: number;
  paymentStatusId: number;
  shippingAddress?: string;
  billingAddress?: string;
  trackingNumber?: string;
  deliveryDate?: string;
  notes?: string;
}
