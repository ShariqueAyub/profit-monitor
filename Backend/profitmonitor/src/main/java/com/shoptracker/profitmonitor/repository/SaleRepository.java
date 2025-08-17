package com.shoptracker.profitmonitor.repository;

import com.shoptracker.profitmonitor.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query("SELECT SUM(s.profit) FROM Sale s")
    Double getTotalProfit();

    @Query("SELECT SUM(s.profit) FROM Sale s WHERE DATE(s.saleDate) = ?1")
    Double findDailyProfit(LocalDate date);

    @Query("SELECT SUM(s.profit) FROM Sale s WHERE DATE(s.saleDate) BETWEEN ?1 AND ?2")
    Double findProfitBetweenDates(LocalDate startDate, LocalDate endDate);
}