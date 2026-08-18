package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.Enrollment;
import vallegrende.edu.pe.backend.repository.EnrollmentRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository repository;

    public List<Enrollment> getAll() {
        return repository.findAll();
    }

    public Optional<Enrollment> getById(Integer id) {
        return repository.findById(id);
    }

    public Enrollment create(Enrollment entity) {
        return repository.save(entity);
    }

    public Enrollment update(Integer id, Enrollment entityDetails) {
        return repository.findById(id).map(existing -> {
            existing.setAcademicYear(entityDetails.getAcademicYear());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setEnrollmentDate(entityDetails.getEnrollmentDate());
            existing.setApprovalDate(entityDetails.getApprovalDate());
            existing.setRejectionReason(entityDetails.getRejectionReason());
            existing.setMonthlyFee(entityDetails.getMonthlyFee());
            existing.setDiscountPercentage(entityDetails.getDiscountPercentage());
            existing.setNotes(entityDetails.getNotes());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Enrollment not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
