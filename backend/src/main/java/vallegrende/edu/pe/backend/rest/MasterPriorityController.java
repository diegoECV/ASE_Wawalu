package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterPriority;
import vallegrende.edu.pe.backend.service.MasterPriorityService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-priorities")
@RequiredArgsConstructor
public class MasterPriorityController {
    private final MasterPriorityService service;

    @GetMapping
    public List<MasterPriority> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterPriority create(@RequestBody MasterPriority entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterPriority> update(@PathVariable Integer id, @RequestBody MasterPriority entityDetails) {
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