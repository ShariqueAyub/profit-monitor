package com.shoptracker.profitmonitor.controller;

import com.shoptracker.profitmonitor.dto.SaleRequest;
import com.shoptracker.profitmonitor.model.Sale;
import com.shoptracker.profitmonitor.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/sales")
//@CrossOrigin(origins = "http://localhost:3000")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
public class SaleController {

    @Autowired
    private SaleService saleService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sale recordSale(@RequestBody SaleRequest request) {
        // Delegate logic to the service layer
        return saleService.addSale(request.getProductId(), request.getSellingPrice());
    }

    @GetMapping
    public List<Sale> getAllSales() {
        return saleService.getAllSales();
    }

    // You can remove this method as the ProfitController now handles it
    // @GetMapping("/profit")
    // public Double getTotalProfit() {
    //     return saleService.getTotalProfit();
    // }
}