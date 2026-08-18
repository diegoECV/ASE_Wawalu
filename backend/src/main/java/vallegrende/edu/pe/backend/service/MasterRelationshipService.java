package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterRelationship;
import vallegrende.edu.pe.backend.repository.MasterRelationshipRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterRelationshipService {
    private final MasterRelationshipRepository repository;

    public List<MasterRelationship> getAll() {
        return repository.findAll();
    }

    public MasterRelationship create(MasterRelationship entity) {
        return repository.save(entity);
    }

    public MasterRelationship update(Integer id, MasterRelationship entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}