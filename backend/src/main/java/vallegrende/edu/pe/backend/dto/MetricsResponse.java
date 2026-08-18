package vallegrende.edu.pe.backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricsResponse {
    private long totalStudents;
    private long totalEnrollments;
    private double totalRevenue;
    private long openSupportTickets;
}
