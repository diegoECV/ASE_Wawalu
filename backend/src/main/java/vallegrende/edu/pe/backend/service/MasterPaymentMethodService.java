package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterPaymentMethod;
import vallegrende.edu.pe.backend.repository.MasterPaymentMethodRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterPaymentMethodService {
    private final MasterPaymentMethodRepository repository;

    public List<MasterPaymentMethod> getAll() {
        return repository.findAll();
    }

    public MasterPaymentMethod create(MasterPaymentMethod entity) {
        return repository.save(entity);
    }

    public MasterPaymentMethod update(Integer id, MasterPaymentMethod entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}