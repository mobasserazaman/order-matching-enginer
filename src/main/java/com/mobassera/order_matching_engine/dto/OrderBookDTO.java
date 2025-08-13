package com.mobassera.order_matching_engine.dto;

import com.mobassera.order_matching_engine.engine.OrderBook;
import com.mobassera.order_matching_engine.model.Order;

import java.util.Map;
import java.util.stream.Collectors;

public class OrderBookDTO {
    public Map<Double, Long> bids;
    public Map<Double, Long> asks;

    public OrderBookDTO(OrderBook orderBook) {
        this.bids = orderBook.getBids().entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().stream().mapToLong(Order::getQuantity).sum()
            ));
        this.asks = orderBook.getAsks().entrySet().stream()
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                e -> e.getValue().stream().mapToLong(Order::getQuantity).sum()
            ));
    }
}
