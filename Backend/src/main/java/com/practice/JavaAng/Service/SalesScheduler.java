package com.practice.JavaAng.Service;

import com.practice.JavaAng.Entity.Product;
import com.practice.JavaAng.Respository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalesScheduler {
    private final ProductRepository productRepository;

    @Scheduled(cron = "0 0 10 * * *")// Cron format: Second, Minute, Hour, Day, Month, Weekday. This runs every day at 10:00 AM
    @Transactional
    public void startDailyFlashSale()
    {
        List<Product> products=productRepository.findAll();

        products.stream()
                .filter(p->p.getStock()!=null && p.getStock()>50)
                .forEach(p->p.setIsFlashSaleActive(true));

        productRepository.saveAll(products);
        System.out.println(">> Flash Sale is now LIVE for high-stock items!");
    }
}
