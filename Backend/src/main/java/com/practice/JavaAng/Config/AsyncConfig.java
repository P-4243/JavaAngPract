package com.practice.JavaAng.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "orderExecutor")
    public Executor orderExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5); // Minimum threads always running
        executor.setMaxPoolSize(10); // Max threads during peak sale
        executor.setQueueCapacity(100); // How many orders to queue before rejecting
        executor.setThreadNamePrefix("OrderThread-");
        executor.initialize();
        return executor;
    }
}
