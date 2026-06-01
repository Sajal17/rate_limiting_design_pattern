package com.sa.RateLimitingAlgorithms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public ResponseEntity<?>test(){
        return  ResponseEntity.ok(
                Map.of("status","SUCCESS",
                        "message","API accessed successfully")
        );
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello";
    }

}
