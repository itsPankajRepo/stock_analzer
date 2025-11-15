package com.stock_analyzer.service;

import com.stock_analyzer.model.Candle;
import com.stock_analyzer.model.StockTick;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class CandleService {

    private final Map<String, InProgressCandle> current = new ConcurrentHashMap<>();
    private final SimpMessagingTemplate template;
    private final IndicatorService indicatorService;
    private final RuleEngineService ruleEngineService;

    public CandleService(SimpMessagingTemplate template, IndicatorService indicatorService, RuleEngineService ruleEngineService) {
        this.template = template;
        this.indicatorService = indicatorService;
        this.ruleEngineService = ruleEngineService;
    }

    public void onTick(StockTick tick) {
        String symbol = tick.getSymbol();
        long ts = tick.getTimestamp();
        long sec = (ts / 1000) * 1000;

        InProgressCandle c = current.computeIfAbsent(symbol, k -> new InProgressCandle(symbol, sec));
        synchronized (c) {
            c.update(tick);
            if (sec > c.startTime) {
                Candle closed = c.build();
                template.convertAndSend("/topic/candles/" + symbol, closed);
                indicatorService.onCandle(closed);
                ruleEngineService.onCandle(closed);
                current.put(symbol, new InProgressCandle(symbol, sec));
            }
        }
    }

    private static class InProgressCandle {
        String symbol;
        long startTime;
        double open = Double.NaN;
        double high = Double.NEGATIVE_INFINITY;
        double low = Double.POSITIVE_INFINITY;
        double close;
        double volume;

        InProgressCandle(String symbol, long startTime) {
            this.symbol = symbol;
            this.startTime = startTime;
        }

        void update(StockTick tick) {
            double p = tick.getPrice();
            if (Double.isNaN(open)) open = p;
            close = p;
            high = Math.max(high, p);
            low = Math.min(low, p);
            volume += tick.getVolume();
        }

        Candle build() {
            return new Candle(symbol, startTime, startTime + 999, open, high, low, close, volume);
        }
    }
}
