package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.Contact;
import vallegrende.edu.pe.backend.service.ContactService;

import vallegrende.edu.pe.backend.service.EmailService;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {
    private final ContactService service;
    private final EmailService emailService;

    @GetMapping
    public List<Contact> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Contact create(@RequestBody Contact entity) {
        Contact created = service.create(entity);
        
        // Enviar correo de confirmación al cliente
        if (created.getEmail() != null && !created.getEmail().isEmpty()) {
            String subject = "Hemos recibido tu mensaje - Wawalu";
            String body = "Hola " + created.getName() + ",\n\n" +
                          "Hemos recibido tu mensaje exitosamente. Nuestro equipo de soporte te contactará muy pronto.\n\n" +
                          "Detalle de tu mensaje:\n" + created.getMessage() + "\n\n" +
                          "Saludos,\nEquipo Wawalu.";
            emailService.sendEmailAsync(created.getEmail(), subject, body);
        }
        
        // Enviar notificación al administrador
        emailService.sendEmailAsync("admin@wawalu.edu.pe", 
            "Nuevo Ticket de Soporte: " + created.getSubject(), 
            "El cliente " + created.getName() + " (" + created.getEmail() + ") ha enviado un mensaje:\n\n" + created.getMessage()
        );

        return created;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> update(@PathVariable Integer id, @RequestBody Contact entityDetails) {
        try {
            return ResponseEntity.ok(service.update(id, entityDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
