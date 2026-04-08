package com.practice.JavaAng.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Async("orderExecutor")
    public CompletableFuture<String> placeOrder(Long productId) {
        // Simulate real-world latency (Payment/Inventory check)
        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        return CompletableFuture.completedFuture("Order #SYL-" + productId + " placed successfully!");
    }
}
