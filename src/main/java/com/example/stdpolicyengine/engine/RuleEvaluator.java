package com.example.stdpolicyengine.engine;

import com.example.stdpolicyengine.dto.PolicyRequest;
import com.example.stdpolicyengine.model.PolicyRule;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class RuleEvaluator {

    public boolean evaluate(PolicyRule rule, PolicyRequest req) {

        // 1. Role check
        if (rule.getRoles() != null &&
                req.getRoles().stream().noneMatch(rule.getRoles()::contains)) {
            return false;
        }

        // 2. IP check
        if (rule.getConditions() != null &&
                rule.getConditions().getIpWhitelist() != null) {

            if (!rule.getConditions().getIpWhitelist().contains(req.getIp())) {
                return false;
            }
        }

        // 3. Time check
        if (rule.getConditions() != null &&
                rule.getConditions().getTimeRange() != null) {

            LocalTime now = LocalTime.now();
            LocalTime from = LocalTime.parse(rule.getConditions().getTimeRange().getFrom());
            LocalTime to = LocalTime.parse(rule.getConditions().getTimeRange().getTo());

            if (now.isBefore(from) || now.isAfter(to)) {
                return false;
            }
        }

        return "ALLOW".equalsIgnoreCase(rule.getEffect());
    }
}