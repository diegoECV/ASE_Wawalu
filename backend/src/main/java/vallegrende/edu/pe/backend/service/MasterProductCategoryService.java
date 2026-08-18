package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterProductCategory;
import vallegrende.edu.pe.backend.repository.MasterProductCategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterProductCategoryService {
    private final MasterProductCategoryRepository repository;

    public List<MasterProductCategory> getAll() {
        return repository.findAll();
    }

    public MasterProductCategory create(MasterProductCategory entity) {
        return repository.save(entity);
    }

    public MasterProductCategory update(Integer id, MasterProductCategory entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}