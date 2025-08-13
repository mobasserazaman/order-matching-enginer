package com.mobassera.order_matching_engine.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Trade {
    private long buyOrderId;
    private long sellOrderId;
    private double price;
    private long quantity;
}
