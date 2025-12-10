package com.example.inventory.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class StockAudit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false)
    private Stock stock;
    private Integer deltaQty;
    private String reason;
    private String userId;
    private Instant createdAt = Instant.now();

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }
    public Integer getDeltaQty() { return deltaQty; }
    public void setDeltaQty(Integer deltaQty) { this.deltaQty = deltaQty; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
