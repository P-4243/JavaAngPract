package com.practice.JavaAng.Config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Order(1) // Runs even BEFORE Spring Security to save resources
public class RateLimitingFilter extends OncePerRequestFilter {

    // Simple In-memory store: IP -> Request Count (For learning RU)
    private final Map<String, Integer> requestCounts = new ConcurrentHashMap<>();
    private static final int MAX_REQUESTS_PER_MINUTE = 10;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String clientIp = request.getRemoteAddr();
        int count = requestCounts.getOrDefault(clientIp, 0);

        if (count >= MAX_REQUESTS_PER_MINUTE) {
            response.setStatus(429); // Syllabus: "Too Many Requests"
            response.getWriter().write("Too many requests - Slow down for the Flash Sale!");
            return;
        }

        requestCounts.put(clientIp, count + 1);
        filterChain.doFilter(request, response);
    }

    // Syllabus: Scheduling Jobs - Clear the map every minute to reset limits
    @Scheduled(fixedRate = 60000)
    public void resetCounts() {
        requestCounts.clear();
    }
}
