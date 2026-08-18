package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterPaymentMethod;
import vallegrende.edu.pe.backend.service.MasterPaymentMethodService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-payment-methods")
@RequiredArgsConstructor
public class MasterPaymentMethodController {
    private final MasterPaymentMethodService service;

    @GetMapping
    public List<MasterPaymentMethod> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterPaymentMethod create(@RequestBody MasterPaymentMethod entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterPaymentMethod> update(@PathVariable Integer id, @RequestBody MasterPaymentMethod entityDetails) {
        try {
            return org.springframework.http.ResponseEntity.ok(service.update(id, entityDetails));
        } catch (RuntimeException e) {
            return org.springframework.http.ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public org.springframework.http.ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return org.springframework.http.ResponseEntity.noContent().build();
    }
}