package com.mobassera.order_matching_engine.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.LinkedBlockingQueue;

import org.springframework.stereotype.Component;

import com.mobassera.order_matching_engine.model.Order;
import com.mobassera.order_matching_engine.model.OrderType;
import com.mobassera.order_matching_engine.model.Trade;


@Component
public class MatchingEngine implements Runnable {
    private final BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();
    private final OrderBook orderBook = new OrderBook();
    private final List<Trade> trades = new ArrayList<>();
    private volatile boolean running = true;

    public MatchingEngine() {
        Thread t = new Thread(this);
        t.setDaemon(true);
        t.start();
    }

    public void submitOrder(Order order) {
        orderQueue.offer(order);
    }

    public List<Trade> getTrades() {
        return trades;
    }

    public OrderBook getOrderBook() {
        return orderBook;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Order order = orderQueue.take();
                long start = System.nanoTime();
                match(order);
                long latency = System.nanoTime() - start;
                System.out.println("Match latency: " + latency / 1_000_000.0 + " ms");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private void match(Order incoming) {
        if (incoming.getType() == OrderType.BUY) {
            matchAgainstBook(incoming, orderBook.getAsks(), true);
        } else {
            matchAgainstBook(incoming, orderBook.getBids(), false);
        }
    }

    private void matchAgainstBook(Order incoming, 
                                   ConcurrentSkipListMap<Double, Queue<Order>> oppositeBook,
                                   boolean buySide) {
        var iterator = oppositeBook.entrySet().iterator();

        while (iterator.hasNext() && incoming.getQuantity() > 0) {
            var entry = iterator.next();
            double price = entry.getKey();

            // Price check
            if (buySide && price > incoming.getPrice()) break;
            if (!buySide && price < incoming.getPrice()) break;

            Queue<Order> queue = entry.getValue();
            while (!queue.isEmpty() && incoming.getQuantity() > 0) {
                Order resting = queue.peek();
                long tradedQty = Math.min(incoming.getQuantity(), resting.getQuantity());
                trades.add(new Trade(
                        buySide ? incoming.getId() : resting.getId(),
                        buySide ? resting.getId() : incoming.getId(),
                        price,
                        tradedQty
                ));

                incoming.setQuantity(incoming.getQuantity() - tradedQty);
                resting.setQuantity(resting.getQuantity() - tradedQty);

                if (resting.getQuantity() == 0) {
                    queue.poll();
                }

                if (queue.isEmpty()) {
                    iterator.remove();
                }
            }
        }

        // If still remaining, add to book
        if (incoming.getQuantity() > 0) {
            orderBook.addOrder(incoming);
        }
    }
}
