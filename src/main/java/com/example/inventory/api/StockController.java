package com.example.inventory.api;

import com.example.inventory.core.StockService;
import com.example.inventory.persistence.entity.Stock;
import com.example.inventory.persistence.entity.StockAudit;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StockController {
    private final StockService service;
    public StockController(StockService service) { this.service = service; }

    @PostMapping("/medicines/{id}/stock")
    public ResponseEntity<Stock> addBatch(@PathVariable Long id, @RequestBody Stock s) {
        return ResponseEntity.status(201).body(service.addBatch(id, s));
    }

    @PutMapping("/stock/{stockId}/adjust")
    public ResponseEntity<Stock> adjust(@PathVariable Long stockId, @RequestParam int delta,
                                        @RequestParam(required=false) String reason) {
        return ResponseEntity.ok(service.adjust(stockId, delta, reason));
    }

    @GetMapping("/medicines/{id}/audit")
    public ResponseEntity<List<StockAudit>> audit(@PathVariable Long id) {
        return ResponseEntity.ok(service.auditForMedicine(id));
    }
}
