package com.example.inventory.persistence.repo;

import com.example.inventory.persistence.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    @Query("select m from Medicine m where (:q = '' or lower(m.name) like lower(concat('%', :q, '%'))) and (:b = '' or lower(m.brand) like lower(concat('%', :b, '%')))")
    List<Medicine> search(@Param("q") String query, @Param("b") String brand);
}
