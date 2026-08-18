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
@Table(name = "enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "student_id", nullable = false)
    private Integer studentId;
    @Column(name = "program_id", nullable = false)
    private Integer programId;
    @Column(name = "academic_year", nullable = false)
    private Integer academicYear;
    @Column(name = "status_id", nullable = false)
    private Integer statusId;
    @Column(name = "enrollment_date")
    private LocalDate enrollmentDate;
    @Column(name = "approval_date")
    private LocalDate approvalDate;
    @Column(name = "rejection_reason")
    private String rejectionReason;
    @Column(name = "monthly_fee")
    private BigDecimal monthlyFee;
    @Column(name = "discount_percentage")
    private BigDecimal discountPercentage;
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
