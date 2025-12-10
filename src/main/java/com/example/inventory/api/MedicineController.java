package com.example.inventory.api;

import com.example.inventory.core.MedicineService;
import com.example.inventory.persistence.entity.Medicine;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@Validated
public class MedicineController {
    private final MedicineService service;
    public MedicineController(MedicineService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<Medicine>> list(@RequestParam(required=false) String query,
                                               @RequestParam(required=false) String brand) {
        return ResponseEntity.ok(service.list(query, brand));
    }

    @PostMapping
    public ResponseEntity<Medicine> create(@RequestBody Medicine m) {
        return ResponseEntity.status(201).body(service.create(m));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicine> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicine> update(@PathVariable Long id, @RequestBody Medicine m) {
        return ResponseEntity.ok(service.update(id, m));
    }
}
