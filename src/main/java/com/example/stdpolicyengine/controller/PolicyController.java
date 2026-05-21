package com.example.stdpolicyengine.controller;

import com.example.stdpolicyengine.dto.PolicyRequest;
import com.example.stdpolicyengine.dto.PolicyResponse;
import com.example.stdpolicyengine.model.PolicyRule;
import com.example.stdpolicyengine.service.PolicyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/policies")
@RequiredArgsConstructor
public class PolicyController {

    private final PolicyService service;

    @PostMapping
    public Mono<Void> save(@RequestBody PolicyRule rule) {
        return service.save(rule);
    }

    @PostMapping("/evaluate")
    public Mono<PolicyResponse> evaluate(@RequestBody PolicyRequest req) {
        return service.evaluate(req);
    }

    @GetMapping
    public Mono<PolicyRule> getRule(@RequestParam String resource, @RequestParam String method) {
        return service.get(resource, method);
    }

    @DeleteMapping
    public Mono<Void> deleteRule(@RequestParam String resource, @RequestParam String method) {
        return service.delete(resource, method);
    }
}
