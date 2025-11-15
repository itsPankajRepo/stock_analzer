package com.stock_analyzer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Candle {
    private String symbol;
    private long startTime;
    private long endTime;
    private double open;
    private double high;
    private double low;
    private double close;
    private double volume;
}
