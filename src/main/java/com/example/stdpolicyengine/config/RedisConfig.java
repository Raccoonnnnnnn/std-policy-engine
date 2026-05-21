package com.example.stdpolicyengine.config;

import com.example.stdpolicyengine.model.PolicyRule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public ReactiveRedisTemplate<String, PolicyRule> redisTemplate(
            ReactiveRedisConnectionFactory factory) {

        Jackson2JsonRedisSerializer<PolicyRule> serializer = new Jackson2JsonRedisSerializer<>(PolicyRule.class);

        RedisSerializationContext.RedisSerializationContextBuilder<String, PolicyRule> builder
                = RedisSerializationContext.newSerializationContext(new StringRedisSerializer());

        RedisSerializationContext<String, PolicyRule> context = builder.value(serializer).build();

        return new ReactiveRedisTemplate<>(factory, context);
    }
}