package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vallegrende.edu.pe.backend.model.Contact;
import vallegrende.edu.pe.backend.repository.ContactRepository;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ContactService {
    private final ContactRepository repository;

    public List<Contact> getAll() {
        return repository.findAll();
    }

    public Optional<Contact> getById(Integer id) {
        return repository.findById(id);
    }

    public Contact create(Contact entity) {
        return repository.save(entity);
    }

    public Contact update(Integer id, Contact entityDetails) {
        return repository.findById(id).map(existing -> {
            existing.setName(entityDetails.getName());
            existing.setEmail(entityDetails.getEmail());
            existing.setPhone(entityDetails.getPhone());
            existing.setSubject(entityDetails.getSubject());
            existing.setMessage(entityDetails.getMessage());
            existing.setTypeId(entityDetails.getTypeId());
            existing.setPriorityId(entityDetails.getPriorityId());
            existing.setStatusId(entityDetails.getStatusId());
            existing.setAssignedTo(entityDetails.getAssignedTo());
            existing.setResponse(entityDetails.getResponse());
            existing.setRespondedAt(entityDetails.getRespondedAt());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Contact not found with id " + id));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
