package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vallegrende.edu.pe.backend.dto.MetricsResponse;
import vallegrende.edu.pe.backend.repository.StudentRepository;
import vallegrende.edu.pe.backend.repository.EnrollmentRepository;
import vallegrende.edu.pe.backend.repository.OrderRepository;
import vallegrende.edu.pe.backend.repository.ContactRepository;

@Service
@RequiredArgsConstructor
public class MetricsService {
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final OrderRepository orderRepository;
    private final ContactRepository contactRepository;

    @Transactional(readOnly = true)
    public MetricsResponse getDashboardMetrics() {
        long totalStudents = studentRepository.count();
        long totalEnrollments = enrollmentRepository.count();
        
        // Ingresos: Suma del total de órdenes
        Double totalRevenue = orderRepository.findAll().stream()
                .mapToDouble(order -> order.getTotalAmount() != null ? order.getTotalAmount().doubleValue() : 0.0)
                .sum();
                
        // Tickets abiertos (contactos cuyo statusId no sea "Resuelto" / 3)
        // Asumiendo que 1 es Pendiente, 2 En Proceso, 3 Resuelto
        long openSupportTickets = contactRepository.findAll().stream()
                .filter(c -> c.getStatusId() != null && c.getStatusId() != 3)
                .count();

        return new MetricsResponse(totalStudents, totalEnrollments, totalRevenue, openSupportTickets);
    }
}
