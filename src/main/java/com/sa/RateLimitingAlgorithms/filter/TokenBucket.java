package com.sa.RateLimitingAlgorithms.filter;

import io.github.bucket4j.Bucket;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Refill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenBucket extends OncePerRequestFilter {

    private final Map<String, Bucket>buckets=new ConcurrentHashMap<>();

    private Bucket createNewBucket(){
        Bandwidth limit=Bandwidth.classic(5, Refill.greedy(5, Duration.ofMinutes(1)));

        return Bucket.builder()
                .addLimit(limit)
                .build();
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
        String userId=request.getHeader("USER_ID");

        if(userId==null || userId.isBlank()){
            userId=request.getRemoteAddr();
        }

        Bucket bucket=buckets.computeIfAbsent(userId,k->createNewBucket());

        if(bucket.tryConsume(1)){
            filterChain.doFilter(request,response);
        }else {
            response.getWriter().write("Rate limit exceeded. Max 5 requests per minute.");
        }
    }
}
