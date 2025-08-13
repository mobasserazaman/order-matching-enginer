package com.mobassera.order_matching_engine.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mobassera.order_matching_engine.engine.MatchingEngine;
import com.mobassera.order_matching_engine.engine.OrderBook;
import com.mobassera.order_matching_engine.model.Order;
import com.mobassera.order_matching_engine.model.Trade;

@Service
public class OrderService {
    private final MatchingEngine engine;

    public OrderService(MatchingEngine engine){
        this.engine = engine;
    }

    public void submitOrder(Order order){
        engine.submitOrder(order);
    }

    public List<Trade> getTrades(){
        return engine.getTrades();
    }

    public OrderBook getOrderBook(){
        return engine.getOrderBook();
    }
    
}
