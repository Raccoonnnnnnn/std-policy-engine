package com.example.stdpolicyengine.engine;

import com.example.stdpolicyengine.dto.PolicyRequest;
import com.example.stdpolicyengine.model.Condition;
import com.example.stdpolicyengine.model.PolicyRule;
import com.example.stdpolicyengine.model.TimeRange;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RuleEvaluatorTest {

    private final RuleEvaluator evaluator = new RuleEvaluator();

    @Test
    void testAllowByRole() {
        PolicyRule rule = PolicyRule.builder()
                .roles(List.of("ADMIN"))
                .effect("ALLOW")
                .build();

        PolicyRequest req = new PolicyRequest();
        req.setRoles(List.of("ADMIN", "USER"));

        assertTrue(evaluator.evaluate(rule, req));
    }

    @Test
    void testDenyByRole() {
        PolicyRule rule = PolicyRule.builder()
                .roles(List.of("ADMIN"))
                .effect("ALLOW")
                .build();

        PolicyRequest req = new PolicyRequest();
        req.setRoles(List.of("USER"));

        assertFalse(evaluator.evaluate(rule, req));
    }

    @Test
    void testDenyByIpWhitelist() {
        Condition cond = new Condition();
        cond.setIpWhitelist(List.of("127.0.0.1"));

        PolicyRule rule = PolicyRule.builder()
                .effect("ALLOW")
                .conditions(cond)
                .build();

        PolicyRequest req = new PolicyRequest();
        req.setIp("192.168.1.1");

        assertFalse(evaluator.evaluate(rule, req));
    }

    @Test
    void testAllowByIpWhitelist() {
        Condition cond = new Condition();
        cond.setIpWhitelist(List.of("127.0.0.1"));

        PolicyRule rule = PolicyRule.builder()
                .effect("ALLOW")
                .conditions(cond)
                .build();

        PolicyRequest req = new PolicyRequest();
        req.setIp("127.0.0.1");

        assertTrue(evaluator.evaluate(rule, req));
    }

    @Test
    void testDenyEffect() {
        PolicyRule rule = PolicyRule.builder()
                .effect("DENY")
                .build();

        PolicyRequest req = new PolicyRequest();
        req.setRoles(List.of());

        assertFalse(evaluator.evaluate(rule, req));
    }
}
