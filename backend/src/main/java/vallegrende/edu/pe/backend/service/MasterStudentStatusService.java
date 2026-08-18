package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterStudentStatus;
import vallegrende.edu.pe.backend.repository.MasterStudentStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterStudentStatusService {
    private final MasterStudentStatusRepository repository;

    public List<MasterStudentStatus> getAll() {
        return repository.findAll();
    }

    public MasterStudentStatus create(MasterStudentStatus entity) {
        return repository.save(entity);
    }

    public MasterStudentStatus update(Integer id, MasterStudentStatus entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}