package com.mobassera.order_matching_engine.model;

import java.util.concurrent.atomic.AtomicLong;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    private static final AtomicLong ID_GENERATOR = new AtomicLong();

    private long id = ID_GENERATOR.incrementAndGet();
    private OrderType type;
    private double price;
    private long quantity;
    private long timestamp = System.nanoTime(); //?
    
}
