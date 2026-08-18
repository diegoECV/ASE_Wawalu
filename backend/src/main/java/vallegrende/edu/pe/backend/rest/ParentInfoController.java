package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.ParentInfo;
import vallegrende.edu.pe.backend.service.ParentInfoService;

import java.util.List;

@RestController
@RequestMapping("/api/parent-info")
@RequiredArgsConstructor
public class ParentInfoController {
    private final ParentInfoService service;

    @GetMapping
    public List<ParentInfo> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParentInfo> getById(@PathVariable Integer id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ParentInfo create(@RequestBody ParentInfo entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParentInfo> update(@PathVariable Integer id, @RequestBody ParentInfo entityDetails) {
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
