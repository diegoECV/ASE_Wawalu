package vallegrende.edu.pe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vallegrende.edu.pe.backend.model.MasterContactType;

@Repository
public interface MasterContactTypeRepository extends JpaRepository<MasterContactType, Integer> {
}
