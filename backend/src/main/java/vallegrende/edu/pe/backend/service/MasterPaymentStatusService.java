package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.MasterPaymentStatus;
import vallegrende.edu.pe.backend.repository.MasterPaymentStatusRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterPaymentStatusService {
    private final MasterPaymentStatusRepository repository;

    public List<MasterPaymentStatus> getAll() {
        return repository.findAll();
    }

    public MasterPaymentStatus create(MasterPaymentStatus entity) {
        return repository.save(entity);
    }

    public MasterPaymentStatus update(Integer id, MasterPaymentStatus entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}