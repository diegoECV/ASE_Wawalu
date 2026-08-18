package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterOrderStatus;
import vallegrende.edu.pe.backend.repository.MasterOrderStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterOrderStatusService {
    private final MasterOrderStatusRepository repository;

    public List<MasterOrderStatus> getAll() {
        return repository.findAll();
    }

    public MasterOrderStatus create(MasterOrderStatus entity) {
        return repository.save(entity);
    }

    public MasterOrderStatus update(Integer id, MasterOrderStatus entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}