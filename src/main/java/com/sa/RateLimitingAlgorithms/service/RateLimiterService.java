package com.sa.RateLimitingAlgorithms.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RateLimiterService {

    private final StringRedisTemplate redisTemplate;

    private static final int LIMIT=5;

    private static final long WINDOW=60;

    public boolean allowRequest(String userId){

        String key="rate_limit :"+userId;

        Long count=redisTemplate.opsForValue().increment(key);

        if(count==1){
            redisTemplate.expire(key, Duration.ofSeconds(WINDOW));
        }

        return count<=LIMIT;
    }
}
