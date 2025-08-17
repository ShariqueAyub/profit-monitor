package com.shoptracker.profitmonitor.controller;

import com.shoptracker.profitmonitor.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/profit")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000"})
public class ProfitController {

    @Autowired
    private SaleService saleService;

    @GetMapping("/total")
    public double getTotalProfit() {
        return saleService.getTotalProfit();
    }

    @GetMapping("/today")
    public double getTodayProfit() {
        return saleService.getTodayProfit();
    }

    @GetMapping("/last-3-days")
    public double getLastThreeDaysProfit() {
        return saleService.getLastThreeDaysProfit();
    }

    @GetMapping("/this-month")
    public double getThisMonthProfit() {
        return saleService.getMonthlyProfit();
    }
}