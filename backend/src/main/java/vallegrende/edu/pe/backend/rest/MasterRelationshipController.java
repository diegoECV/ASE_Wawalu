package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterRelationship;
import vallegrende.edu.pe.backend.service.MasterRelationshipService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-relationships")
@RequiredArgsConstructor
public class MasterRelationshipController {
    private final MasterRelationshipService service;

    @GetMapping
    public List<MasterRelationship> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterRelationship create(@RequestBody MasterRelationship entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterRelationship> update(@PathVariable Integer id, @RequestBody MasterRelationship entityDetails) {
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