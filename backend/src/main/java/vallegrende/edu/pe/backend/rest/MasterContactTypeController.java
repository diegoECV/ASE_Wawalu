package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterContactType;
import vallegrende.edu.pe.backend.service.MasterContactTypeService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-contact-types")
@RequiredArgsConstructor
public class MasterContactTypeController {
    private final MasterContactTypeService service;

    @GetMapping
    public List<MasterContactType> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterContactType create(@RequestBody MasterContactType entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterContactType> update(@PathVariable Integer id, @RequestBody MasterContactType entityDetails) {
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