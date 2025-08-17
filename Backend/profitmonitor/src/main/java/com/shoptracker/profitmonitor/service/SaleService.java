package com.shoptracker.profitmonitor.service;

import com.shoptracker.profitmonitor.model.Sale;
import com.shoptracker.profitmonitor.model.Product;
import com.shoptracker.profitmonitor.repository.SaleRepository;
import com.shoptracker.profitmonitor.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ProductRepository productRepository;

    public Sale addSale(Long productId, double sellingPrice) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with ID: " + productId));

        Sale sale = new Sale();
        sale.setProduct(product);
        sale.setSellingPrice(sellingPrice);

        // Calculate and set profit and saleDate
        double profit = sellingPrice - product.getCostPrice();
        sale.setProfit(profit);
        sale.setSaleDate(LocalDateTime.now());

        return saleRepository.save(sale);
    }

    public double getTotalProfit() {
        List<Sale> sales = saleRepository.findAll();
        double totalProfit = 0.0;
        for (Sale sale : sales) {
            totalProfit += sale.getProfit();
        }
        return totalProfit;
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // New methods for profit by date
    public double getTodayProfit() {
        Double profit = saleRepository.findDailyProfit(LocalDate.now());
        return profit != null ? profit : 0.0;
    }

    public double getLastThreeDaysProfit() {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(2);
        Double profit = saleRepository.findProfitBetweenDates(startDate, endDate);
        return profit != null ? profit : 0.0;
    }

    public double getMonthlyProfit() {
        LocalDate startDate = LocalDate.now().withDayOfMonth(1);
        LocalDate endDate = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        Double profit = saleRepository.findProfitBetweenDates(startDate, endDate);
        return profit != null ? profit : 0.0;
    }
}