package com.example.inventory.core;

import com.example.inventory.persistence.entity.Medicine;
import com.example.inventory.persistence.repo.MedicineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List; import java.util.Optional;

@Service
public class MedicineService {
    private final MedicineRepository repo;
    public MedicineService(MedicineRepository repo) { this.repo = repo; }

    public List<Medicine> list(String query, String brand) {
        if (query == null && brand == null) return repo.findAll();
        return repo.search(query == null ? "" : query, brand == null ? "" : brand);
    }

    @Transactional
    public Medicine create(Medicine m) { return repo.save(m); }

    public Optional<Medicine> get(Long id) { return repo.findById(id); }

    @Transactional
    public Medicine update(Long id, Medicine m) {
        Medicine cur = repo.findById(id).orElseThrow();
        cur.setName(m.getName()); cur.setBrand(m.getBrand());
        cur.setStrength(m.getStrength()); cur.setForm(m.getForm());
        cur.setSalt(m.getSalt()); cur.setPackSize(m.getPackSize());
        cur.setSku(m.getSku()); cur.setHsn(m.getHsn()); cur.setMrp(m.getMrp());
        return repo.save(cur);
    }
}
