package com.stock_analyzer.service;


import com.stock_analyzer.model.StockTick;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Random;

@Service
@Slf4j
public class StockStreamService {


    private final CandleService candleService;

    public StockStreamService(CandleService candleService) {
        this.candleService = candleService;
    }

    @PostConstruct
    public void init() {
        log.info("StockStreamService started. Using simulated ticks.");
    }

    @Scheduled(fixedRate = 1000)
    public void simulateTick() {
        Random r = new Random();
        double price = 109 + r.nextDouble() * 15 - 7;
        double volume = 100 + r.nextDouble() * 1000;
        StockTick tick = new StockTick("PW", Instant.now().toEpochMilli(), price, volume);
        candleService.onTick(tick);
    }
}
