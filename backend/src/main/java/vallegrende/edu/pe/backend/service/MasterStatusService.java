package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterStatus;
import vallegrende.edu.pe.backend.repository.MasterStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterStatusService {
    private final MasterStatusRepository repository;

    public List<MasterStatus> getAll() {
        return repository.findAll();
    }

    public MasterStatus create(MasterStatus entity) {
        return repository.save(entity);
    }

    public MasterStatus update(Integer id, MasterStatus entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}