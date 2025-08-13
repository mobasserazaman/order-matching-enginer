package com.mobassera.order_matching_engine.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobassera.order_matching_engine.dto.OrderBookDTO;
import com.mobassera.order_matching_engine.model.Order;
import com.mobassera.order_matching_engine.model.Trade;
import com.mobassera.order_matching_engine.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }

    @PostMapping("/orders")
    public String submitOrder(@RequestBody Order order) {
        service.submitOrder(order);
        return "Order submitted: " + order.getId();
    }

    @GetMapping("/trades")
    public List<Trade> getTrades() {
        return service.getTrades();
    }

    @GetMapping("/orderbook")
    public OrderBookDTO getOrderBook() {
       return new OrderBookDTO(service.getOrderBook());
    }
    
    
    
    
}
