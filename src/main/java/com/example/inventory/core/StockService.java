package com.example.inventory.core;

import com.example.inventory.persistence.entity.Stock;
import com.example.inventory.persistence.entity.StockAudit;
import com.example.inventory.persistence.entity.Medicine;
import com.example.inventory.persistence.repo.StockRepository;
import com.example.inventory.persistence.repo.StockAuditRepository;
import com.example.inventory.persistence.repo.MedicineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StockService {
    private final StockRepository stockRepo;
    private final StockAuditRepository auditRepo;
    private final MedicineRepository medRepo;
    public StockService(StockRepository s, StockAuditRepository a, MedicineRepository m) {
        this.stockRepo = s; this.auditRepo = a; this.medRepo = m;
    }

    @Transactional
    public Stock addBatch(Long medicineId, Stock s) {
        Medicine med = medRepo.findById(medicineId).orElseThrow();
        s.setMedicine(med);
        return stockRepo.save(s);
    }

    @Transactional
    public Stock adjust(Long stockId, int delta, String reason) {
        Stock st = stockRepo.findById(stockId).orElseThrow();
        st.setCurrentQty(st.getCurrentQty() + delta);
        Stock res = stockRepo.save(st);
        StockAudit audit = new StockAudit();
        audit.setStock(st); audit.setDeltaQty(delta); audit.setReason(reason);
        auditRepo.save(audit);
        return res;
    }

    public List<StockAudit> auditForMedicine(Long medicineId) {
        return auditRepo.findByMedicineId(medicineId);
    }
}
