package com.example.inventory.persistence.repo;

import com.example.inventory.persistence.entity.StockAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface StockAuditRepository extends JpaRepository<StockAudit, Long> {
    @Query("select a from StockAudit a where a.stock.medicine.id = :mid order by a.createdAt desc")
    List<StockAudit> findByMedicineId(@Param("mid") Long medicineId);
}
