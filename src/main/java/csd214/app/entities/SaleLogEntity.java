package csd214.app.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SaleLogEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productId;
    private double priceSoldAt;
    private LocalDateTime timestamp;

    public SaleLogEntity() {}

    public SaleLogEntity(String productId, double price) {
        this.productId = productId;
        this.priceSoldAt = price;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public double getPriceSoldAt() { return priceSoldAt; }
    public void setPriceSoldAt(double priceSoldAt) { this.priceSoldAt = priceSoldAt; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}