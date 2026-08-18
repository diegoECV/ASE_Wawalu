package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterProductCategory;
import vallegrende.edu.pe.backend.service.MasterProductCategoryService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-product-categories")
@RequiredArgsConstructor
public class MasterProductCategoryController {
    private final MasterProductCategoryService service;

    @GetMapping
    public List<MasterProductCategory> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterProductCategory create(@RequestBody MasterProductCategory entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterProductCategory> update(@PathVariable Integer id, @RequestBody MasterProductCategory entityDetails) {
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