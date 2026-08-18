package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterPaymentStatus;
import vallegrende.edu.pe.backend.service.MasterPaymentStatusService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-payment-statuses")
@RequiredArgsConstructor
public class MasterPaymentStatusController {
    private final MasterPaymentStatusService service;

    @GetMapping
    public List<MasterPaymentStatus> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterPaymentStatus create(@RequestBody MasterPaymentStatus entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterPaymentStatus> update(@PathVariable Integer id, @RequestBody MasterPaymentStatus entityDetails) {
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