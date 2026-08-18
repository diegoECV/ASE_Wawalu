package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterStatus;
import vallegrende.edu.pe.backend.service.MasterStatusService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-statuses")
@RequiredArgsConstructor
public class MasterStatusController {
    private final MasterStatusService service;

    @GetMapping
    public List<MasterStatus> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterStatus create(@RequestBody MasterStatus entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterStatus> update(@PathVariable Integer id, @RequestBody MasterStatus entityDetails) {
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