package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterContactType;
import vallegrende.edu.pe.backend.repository.MasterContactTypeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterContactTypeService {
    private final MasterContactTypeRepository repository;

    public List<MasterContactType> getAll() {
        return repository.findAll();
    }

    public MasterContactType create(MasterContactType entity) {
        return repository.save(entity);
    }

    public MasterContactType update(Integer id, MasterContactType entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}