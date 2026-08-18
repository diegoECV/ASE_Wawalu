package vallegrende.edu.pe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vallegrende.edu.pe.backend.model.MasterPriority;

@Repository
public interface MasterPriorityRepository extends JpaRepository<MasterPriority, Integer> {
}
