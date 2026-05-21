package com.example.stdpolicyengine.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyUpdateConsumerService {

    private final ReactiveStringRedisTemplate redisTemplate;

    @KafkaListener(topics = "threat-detected")
    public void handleThreat(String ip) {

        String key = "blocked:" + ip;

        redisTemplate.opsForValue().set(key, "true").subscribe();
    }
}
