package vallegrende.edu.pe.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "order_number", nullable = false, unique = true, length = 20)
    private String orderNumber;
    @Column(name = "user_id", nullable = false)
    private Integer userId;
    @Column(nullable = false)
    private BigDecimal subtotal;
    @Column(name = "tax_amount")
    private BigDecimal taxAmount;
    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount;
    @Column(name = "discount_amount")
    private BigDecimal discountAmount;
    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;
    @Column(name = "status_id", nullable = false)
    private Integer statusId;
    @Column(name = "payment_method_id")
    private Integer paymentMethodId;
    @Column(name = "payment_status_id", nullable = false)
    private Integer paymentStatusId;
    @Column(name = "shipping_address")
    private String shippingAddress;
    @Column(name = "billing_address")
    private String billingAddress;
    @Column(name = "tracking_number", length = 100)
    private String trackingNumber;
    @Column(name = "delivery_date")
    private LocalDate deliveryDate;
    private String notes;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
