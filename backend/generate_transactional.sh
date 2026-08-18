#!/bin/bash

PACKAGE_MODEL="vallegrende.edu.pe.backend.model"
PACKAGE_REPO="vallegrende.edu.pe.backend.repository"
PACKAGE_SERVICE="vallegrende.edu.pe.backend.service"
PACKAGE_REST="vallegrende.edu.pe.backend.rest"

DIR_MODEL="src/main/java/vallegrende/edu/pe/backend/model"
DIR_REPO="src/main/java/vallegrende/edu/pe/backend/repository"
DIR_SERVICE="src/main/java/vallegrende/edu/pe/backend/service"
DIR_REST="src/main/java/vallegrende/edu/pe/backend/rest"

generate_transactional() {
    ENTITY_NAME=$1
    TABLE_NAME=$2
    FIELDS_MODEL=$3
    FIELDS_SERVICE=$4

    # Model
    cat <<EOF > $DIR_MODEL/${ENTITY_NAME}.java
package $PACKAGE_MODEL;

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
@Table(name = "$TABLE_NAME")
public class $ENTITY_NAME {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

$FIELDS_MODEL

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
EOF

    # Repository
    cat <<EOF > $DIR_REPO/${ENTITY_NAME}Repository.java
package $PACKAGE_REPO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import $PACKAGE_MODEL.$ENTITY_NAME;

@Repository
public interface ${ENTITY_NAME}Repository extends JpaRepository<$ENTITY_NAME, Integer> {
}
EOF

    # Service
    cat <<EOF > $DIR_SERVICE/${ENTITY_NAME}Service.java
package $PACKAGE_SERVICE;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import $PACKAGE_MODEL.$ENTITY_NAME;
import $PACKAGE_REPO.${ENTITY_NAME}Repository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ${ENTITY_NAME}Service {
    private final ${ENTITY_NAME}Repository repository;

    public List<$ENTITY_NAME> getAll() {
        return repository.findAll();
    }

    public Optional<$ENTITY_NAME> getById(Integer id) {
        return repository.findById(id);
    }

    public $ENTITY_NAME create($ENTITY_NAME entity) {
        return repository.save(entity);
    }

    public $ENTITY_NAME update(Integer id, $ENTITY_NAME entityDetails) {
        return repository.findById(id).map(existing -> {
$FIELDS_SERVICE
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("$ENTITY_NAME not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
EOF

    # Controller
    ENDPOINT_NAME=$(echo $TABLE_NAME | sed -e 's/_/-/g')
    cat <<EOF > $DIR_REST/${ENTITY_NAME}Controller.java
package $PACKAGE_REST;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import $PACKAGE_MODEL.$ENTITY_NAME;
import $PACKAGE_SERVICE.${ENTITY_NAME}Service;

import java.util.List;

@RestController
@RequestMapping("/api/${ENDPOINT_NAME}")
@RequiredArgsConstructor
public class ${ENTITY_NAME}Controller {
    private final ${ENTITY_NAME}Service service;

    @GetMapping
    public List<$ENTITY_NAME> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<$ENTITY_NAME> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public $ENTITY_NAME create(@RequestBody $ENTITY_NAME entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<$ENTITY_NAME> update(@PathVariable Integer id, @RequestBody $ENTITY_NAME entityDetails) {
        try {
            return ResponseEntity.ok(service.update(id, entityDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
EOF
}

# 1. ParentInfo
PARENT_INFO_MODEL="    @Column(name = \"user_id\", nullable = false)
    private Integer userId;
    @Column(nullable = false, length = 8)
    private String dni;
    private String occupation;
    private String workplace;
    @Column(name = \"relationship_id\", nullable = false)
    private Integer relationshipId;
    @Column(name = \"emergency_contact\")
    private String emergencyContact;
    @Column(name = \"emergency_phone\")
    private String emergencyPhone;
    private String notes;"
PARENT_INFO_SVC="            existing.setDni(entityDetails.getDni());
            existing.setOccupation(entityDetails.getOccupation());
            existing.setWorkplace(entityDetails.getWorkplace());
            existing.setRelationshipId(entityDetails.getRelationshipId());
            existing.setEmergencyContact(entityDetails.getEmergencyContact());
            existing.setEmergencyPhone(entityDetails.getEmergencyPhone());
            existing.setNotes(entityDetails.getNotes());"
generate_transactional "ParentInfo" "parent_info" "$PARENT_INFO_MODEL" "$PARENT_INFO_SVC"

# 2. Contact
CONTACT_MODEL="    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = false, length = 100)
    private String email;
    @Column(length = 20)
    private String phone;
    @Column(length = 200)
    private String subject;
    @Column(nullable = false)
    private String message;
    @Column(name = \"type_id\")
    private Integer typeId;
    @Column(name = \"priority_id\")
    private Integer priorityId;
    @Column(name = \"status_id\")
    private Integer statusId;
    @Column(name = \"assigned_to\")
    private Integer assignedTo;
    private String response;
    @Column(name = \"responded_at\")
    private LocalDateTime respondedAt;"
CONTACT_SVC="            existing.setName(entityDetails.getName());
            existing.setEmail(entityDetails.getEmail());
            existing.setPhone(entityDetails.getPhone());
            existing.setSubject(entityDetails.getSubject());
            existing.setMessage(entityDetails.getMessage());
            existing.setTypeId(entityDetails.getTypeId());
            existing.setPriorityId(entityDetails.getPriorityId());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setAssignedTo(entityDetails.getAssignedTo());
            existing.setResponse(entityDetails.getResponse());
            existing.setRespondedAt(entityDetails.getRespondedAt());"
generate_transactional "Contact" "contacts" "$CONTACT_MODEL" "$CONTACT_SVC"

# 3. Enrollment
ENROLL_MODEL="    @Column(name = \"student_id\", nullable = false)
    private Integer studentId;
    @Column(name = \"program_id\", nullable = false)
    private Integer programId;
    @Column(name = \"academic_year\", nullable = false)
    private Integer academicYear;
    @Column(name = \"status_id\", nullable = false)
    private Integer statusId;
    @Column(name = \"enrollment_date\")
    private LocalDate enrollmentDate;
    @Column(name = \"approval_date\")
    private LocalDate approvalDate;
    @Column(name = \"rejection_reason\")
    private String rejectionReason;
    @Column(name = \"monthly_fee\")
    private BigDecimal monthlyFee;
    @Column(name = \"discount_percentage\")
    private BigDecimal discountPercentage;
    private String notes;"
ENROLL_SVC="            existing.setAcademicYear(entityDetails.getAcademicYear());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setEnrollmentDate(entityDetails.getEnrollmentDate());
            existing.setApprovalDate(entityDetails.getApprovalDate());
            existing.setRejectionReason(entityDetails.getRejectionReason());
            existing.setMonthlyFee(entityDetails.getMonthlyFee());
            existing.setDiscountPercentage(entityDetails.getDiscountPercentage());
            existing.setNotes(entityDetails.getNotes());"
generate_transactional "Enrollment" "enrollments" "$ENROLL_MODEL" "$ENROLL_SVC"

# 4. Order
ORDER_MODEL="    @Column(name = \"order_number\", nullable = false, unique = true, length = 20)
    private String orderNumber;
    @Column(name = \"user_id\", nullable = false)
    private Integer userId;
    @Column(nullable = false)
    private BigDecimal subtotal;
    @Column(name = \"tax_amount\")
    private BigDecimal taxAmount;
    @Column(name = \"shipping_amount\")
    private BigDecimal shippingAmount;
    @Column(name = \"discount_amount\")
    private BigDecimal discountAmount;
    @Column(name = \"total_amount\", nullable = false)
    private BigDecimal totalAmount;
    @Column(name = \"status_id\", nullable = false)
    private Integer statusId;
    @Column(name = \"payment_method_id\")
    private Integer paymentMethodId;
    @Column(name = \"payment_status_id\", nullable = false)
    private Integer paymentStatusId;
    @Column(name = \"shipping_address\")
    private String shippingAddress;
    @Column(name = \"billing_address\")
    private String billingAddress;
    @Column(name = \"tracking_number\", length = 100)
    private String trackingNumber;
    @Column(name = \"delivery_date\")
    private LocalDate deliveryDate;
    private String notes;"
ORDER_SVC="            existing.setSubtotal(entityDetails.getSubtotal());
            existing.setTaxAmount(entityDetails.getTaxAmount());
            existing.setShippingAmount(entityDetails.getShippingAmount());
            existing.setDiscountAmount(entityDetails.getDiscountAmount());
            existing.setTotalAmount(entityDetails.getTotalAmount());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setPaymentMethodId(entityDetails.getPaymentMethodId());
            existing.setPaymentStatusId(entityDetails.getPaymentStatusId());
            existing.setShippingAddress(entityDetails.getShippingAddress());
            existing.setBillingAddress(entityDetails.getBillingAddress());
            existing.setTrackingNumber(entityDetails.getTrackingNumber());
            existing.setDeliveryDate(entityDetails.getDeliveryDate());
            existing.setNotes(entityDetails.getNotes());"
generate_transactional "Order" "orders" "$ORDER_MODEL" "$ORDER_SVC"

# 5. OrderDetail
ORDER_DETAIL_MODEL="    @Column(name = \"order_id\", nullable = false)
    private Integer orderId;
    @Column(name = \"product_id\", nullable = false)
    private Integer productId;
    @Column(name = \"product_name\", nullable = false, length = 100)
    private String productName;
    @Column(nullable = false)
    private Integer quantity;
    @Column(name = \"unit_price\", nullable = false)
    private BigDecimal unitPrice;
    @Column(name = \"total_price\", nullable = false)
    private BigDecimal totalPrice;
    @Column(name = \"selected_size\", length = 10)
    private String selectedSize;
    @Column(name = \"selected_color\", length = 30)
    private String selectedColor;"
ORDER_DETAIL_SVC="            existing.setQuantity(entityDetails.getQuantity());
            existing.setUnitPrice(entityDetails.getUnitPrice());
            existing.setTotalPrice(entityDetails.getTotalPrice());
            existing.setSelectedSize(entityDetails.getSelectedSize());
            existing.setSelectedColor(entityDetails.getSelectedColor());"
generate_transactional "OrderDetail" "order_details" "$ORDER_DETAIL_MODEL" "$ORDER_DETAIL_SVC"

echo "Transactional tables generated successfully."
