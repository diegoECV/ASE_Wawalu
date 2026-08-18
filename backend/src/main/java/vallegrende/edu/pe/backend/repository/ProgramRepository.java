package vallegrende.edu.pe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vallegrende.edu.pe.backend.model.Program;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Integer> {
}
