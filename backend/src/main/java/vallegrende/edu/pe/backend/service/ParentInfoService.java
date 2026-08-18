package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.ParentInfo;
import vallegrende.edu.pe.backend.repository.ParentInfoRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ParentInfoService {
    private final ParentInfoRepository repository;

    public List<ParentInfo> getAll() {
        return repository.findAll();
    }

    public Optional<ParentInfo> getById(Integer id) {
        return repository.findById(id);
    }

    public ParentInfo create(ParentInfo entity) {
        return repository.save(entity);
    }

    public ParentInfo update(Integer id, ParentInfo entityDetails) {
        return repository.findById(id).map(existing -> {
            existing.setDni(entityDetails.getDni());
            existing.setOccupation(entityDetails.getOccupation());
            existing.setWorkplace(entityDetails.getWorkplace());
            existing.setRelationshipId(entityDetails.getRelationshipId());
            existing.setEmergencyContact(entityDetails.getEmergencyContact());
            existing.setEmergencyPhone(entityDetails.getEmergencyPhone());
            existing.setNotes(entityDetails.getNotes());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("ParentInfo not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
