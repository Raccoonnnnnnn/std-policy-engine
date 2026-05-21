package com.example.stdpolicyengine.service;

import com.example.stdpolicyengine.dto.PolicyRequest;
import com.example.stdpolicyengine.dto.PolicyResponse;
import com.example.stdpolicyengine.engine.RuleEvaluator;
import com.example.stdpolicyengine.model.PolicyRule;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PolicyService {

    private final ReactiveRedisTemplate<String, PolicyRule> redis;
    private final RuleEvaluator evaluator;

    private String key(String resource, String method) {
        return "policy:" + resource + ":" + method;
    }

    public Mono<Void> save(PolicyRule rule) {
        return redis.opsForValue()
                .set(key(rule.getResource(), rule.getMethod()), rule)
                .then();
    }

    public Mono<PolicyRule> get(String resource, String method) {
        return redis.opsForValue().get(key(resource, method));
    }

    public Mono<PolicyResponse> evaluate(PolicyRequest req) {

        return get(req.getResource(), req.getMethod())
                .map(rule -> {
                    boolean allow = evaluator.evaluate(rule, req);
                    return new PolicyResponse(allow, allow ? "ALLOW" : "DENY");
                })
                .defaultIfEmpty(new PolicyResponse(false, "NO_RULE"));
    }

    public Mono<Void> delete(String resource, String method) {
        return redis.opsForValue().delete(key(resource, method)).then();
    }
}
