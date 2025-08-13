package com.mobassera.order_matching_engine.engine;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentSkipListMap;

import com.mobassera.order_matching_engine.model.Order;
import com.mobassera.order_matching_engine.model.OrderType;


public class OrderBook {
    private final ConcurrentSkipListMap<Double, Queue<Order>> bids;
    private final ConcurrentSkipListMap<Double, Queue<Order>> asks;

    public OrderBook() {
        bids = new ConcurrentSkipListMap<>(Comparator.reverseOrder()); // highest first
        asks = new ConcurrentSkipListMap<>(Comparator.naturalOrder()); // lowest first
    }

    public ConcurrentSkipListMap<Double, Queue<Order>> getBids() {
        return bids;
    }

    public ConcurrentSkipListMap<Double, Queue<Order>> getAsks() {
        return asks;
    }

    public void printOrderBook() {
    System.out.println("Order Book:");

    System.out.println("BIDS (price desc):");
    bids.forEach((price, queue) -> {
        long totalQty = queue.stream().mapToLong(Order::getQuantity).sum();
        System.out.println("Price: " + price + " | Total Quantity: " + totalQty + " | Orders: " + queue.size());
    });

    System.out.println("ASKS (price asc):");
    asks.forEach((price, queue) -> {
        long totalQty = queue.stream().mapToLong(Order::getQuantity).sum();
        System.out.println("Price: " + price + " | Total Quantity: " + totalQty + " | Orders: " + queue.size());
    });
}


    public void addOrder(Order order) {
        System.out.println("Adding order");
        ConcurrentSkipListMap<Double, Queue<Order>> book = 
            (order.getType() == OrderType.BUY) ? bids : asks;

        book.computeIfAbsent(order.getPrice(), k -> new LinkedList<>()).add(order);
        printOrderBook();
    }
}
