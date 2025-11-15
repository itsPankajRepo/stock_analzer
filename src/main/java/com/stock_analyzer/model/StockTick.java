package com.stock_analyzer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockTick {
    private String symbol;
    private long timestamp;
    private double price;
    private double volume;
}
