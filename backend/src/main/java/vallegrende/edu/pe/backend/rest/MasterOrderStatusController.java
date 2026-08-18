package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterOrderStatus;
import vallegrende.edu.pe.backend.service.MasterOrderStatusService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-order-statuses")
@RequiredArgsConstructor
public class MasterOrderStatusController {
    private final MasterOrderStatusService service;

    @GetMapping
    public List<MasterOrderStatus> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterOrderStatus create(@RequestBody MasterOrderStatus entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterOrderStatus> update(@PathVariable Integer id, @RequestBody MasterOrderStatus entityDetails) {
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