package vallegrende.edu.pe.backend.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.model.MasterStudentStatus;
import vallegrende.edu.pe.backend.service.MasterStudentStatusService;

import java.util.List;

@RestController
@RequestMapping("/api/master/master-student-statuses")
@RequiredArgsConstructor
public class MasterStudentStatusController {
    private final MasterStudentStatusService service;

    @GetMapping
    public List<MasterStudentStatus> getAll() {
        return service.getAll();
    }

    @PostMapping
    public MasterStudentStatus create(@RequestBody MasterStudentStatus entity) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public org.springframework.http.ResponseEntity<MasterStudentStatus> update(@PathVariable Integer id, @RequestBody MasterStudentStatus entityDetails) {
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