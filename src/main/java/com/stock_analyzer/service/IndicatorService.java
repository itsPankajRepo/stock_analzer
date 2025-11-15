package com.stock_analyzer.service;


import com.stock_analyzer.model.Candle;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Deque;
import java.util.LinkedList;

@Service
@Slf4j
public class IndicatorService {


    private final Deque<Double> recentCloses = new LinkedList<>();
    private final int MAX = 200;

    public void onCandle(Candle candle) {
        double close = candle.getClose();
        recentCloses.addLast(close);
        if (recentCloses.size() > MAX) recentCloses.removeFirst();

        double sma20 = sma(20);
        double sma50 = sma(50);

        log.debug("Indicators for {} => SMA20={}, SMA50={}", candle.getSymbol(), sma20, sma50);
    }

    private double sma(int period) {
        if (recentCloses.size() < period) return Double.NaN;
        return recentCloses.stream().skip(recentCloses.size() - period)
                .mapToDouble(Double::doubleValue)
                .average().orElse(Double.NaN);
    }
}
