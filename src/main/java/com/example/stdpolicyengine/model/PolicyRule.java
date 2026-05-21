package com.example.stdpolicyengine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicyRule {

    private String id;

    private String resource;   // /api/orders
    private String method;     // GET, POST

    private String effect;     // ALLOW / DENY

    private List<String> roles;

    private Condition conditions;
}
