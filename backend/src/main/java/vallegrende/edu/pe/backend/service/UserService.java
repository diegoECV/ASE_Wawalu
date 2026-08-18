package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vallegrende.edu.pe.backend.model.User;
import vallegrende.edu.pe.backend.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<User> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<User> getById(Integer id) {
        return repository.findById(id);
    }

    @Transactional
    public User create(User entity) {
        // Encriptar la contraseña si viene definida
        if (entity.getPassword() != null && !entity.getPassword().isEmpty()) {
            entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        }
        return repository.save(entity);
    }

    @Transactional
    public User update(Integer id, User entityDetails) {
        return repository.findById(id).map(entity -> {
            entity.setName(entityDetails.getName());
            entity.setEmail(entityDetails.getEmail());
            entity.setRole(entityDetails.getRole());
            entity.setIsAdmin(entityDetails.getIsAdmin());
            entity.setPhone(entityDetails.getPhone());
            entity.setAddress(entityDetails.getAddress());
            entity.setIsActive(entityDetails.getIsActive());
            
            // Si mandan una nueva contraseña, la encriptamos
            if (entityDetails.getPassword() != null && !entityDetails.getPassword().isEmpty()) {
                entity.setPassword(passwordEncoder.encode(entityDetails.getPassword()));
            }

            return repository.save(entity);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
