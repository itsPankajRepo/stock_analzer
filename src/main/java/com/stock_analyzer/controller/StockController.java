package com.stock_analyzer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
public class StockController {

    @GetMapping("/watchlist")
    public List<String> watchlist() {
        return List.of("PW", "HDFC", "RELIANCE", "INFY");
    }
}
