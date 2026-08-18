package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterPriority;
import vallegrende.edu.pe.backend.repository.MasterPriorityRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterPriorityService {
    private final MasterPriorityRepository repository;

    public List<MasterPriority> getAll() {
        return repository.findAll();
    }

    public MasterPriority create(MasterPriority entity) {
        return repository.save(entity);
    }

    public MasterPriority update(Integer id, MasterPriority entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}