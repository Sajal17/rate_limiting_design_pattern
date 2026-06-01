package com.sa.RateLimitingAlgorithms.manualcontroller;

import com.sa.RateLimitingAlgorithms.manual.FixedWindowCounter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


public class TestController {
    private final FixedWindowCounter counter=new FixedWindowCounter(60,5);

    @GetMapping("/test")
    public String test() {
        if (counter.allowRequest()) {
            return "Request Allowed";
        }
        return "Rate Limit Exceeded";
    }
}
