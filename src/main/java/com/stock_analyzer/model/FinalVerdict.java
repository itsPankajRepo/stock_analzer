package com.stock_analyzer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FinalVerdict {
    private String symbol;
    private long timestamp;
    private String decision;
    private String reason;
}
