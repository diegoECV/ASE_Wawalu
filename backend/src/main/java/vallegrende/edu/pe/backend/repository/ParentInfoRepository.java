package vallegrende.edu.pe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vallegrende.edu.pe.backend.model.ParentInfo;

@Repository
public interface ParentInfoRepository extends JpaRepository<ParentInfo, Integer> {
}
