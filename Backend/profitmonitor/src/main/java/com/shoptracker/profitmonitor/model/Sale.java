package com.shoptracker.profitmonitor.model;



import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.shoptracker.profitmonitor.model.Product;




@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private double sellingPrice;
    private double profit;
    private LocalDateTime saleDate;

    public Sale() {}

    public Sale(Product product, double sellingPrice, double profit, LocalDateTime saleDate) {
        this.product = product;
        this.sellingPrice = sellingPrice;
        this.profit = profit;
        this.saleDate = saleDate;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public double getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }

    public double getProfit() { return profit; }
    public void setProfit(double profit) { this.profit = profit; }

    public LocalDateTime getSaleDate() { return saleDate; }
    public void setSaleDate(LocalDateTime saleDate) { this.saleDate = saleDate; }
}
