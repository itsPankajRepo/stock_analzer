package com.stock_analyzer.service;


import com.stock_analyzer.model.Candle;
import com.stock_analyzer.model.FinalVerdict;

import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RuleEngineService {


    private final SimpMessagingTemplate template;

    public RuleEngineService(SimpMessagingTemplate template) {
        this.template = template;
    }

    public void onCandle(Candle candle) {
        double open = candle.getOpen();
        double close = candle.getClose();
        double change = (close - open) / open * 100.0;

        String decision;
        String reason;

        if (change >= 1.0) {
            decision = "HOLD";
            reason = "Positive momentum detected.";
        } else if (change <= -1.0) {
            decision = "SELL";
            reason = "Negative candle momentum.";
        } else {
            decision = "WAIT";
            reason = "Sideways movement.";
        }

        FinalVerdict verdict = new FinalVerdict(candle.getSymbol(), candle.getEndTime(), decision, reason);
        template.convertAndSend("/topic/verdict/" + candle.getSymbol(), verdict);

        log.info("Verdict {} => {} ({})", candle.getSymbol(), decision, reason);
    }
}
