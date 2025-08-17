package com.shoptracker.profitmonitor.dto;

import java.time.LocalDateTime;

public class SaleRequest {
    private Long productId;
    private double sellingPrice;
    private LocalDateTime saleDate;

    public SaleRequest() {
    }

    public SaleRequest(Long productId, double sellingPrice, LocalDateTime saleDate) {
        this.productId = productId;
        this.sellingPrice = sellingPrice;
        this.saleDate = saleDate;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }
}