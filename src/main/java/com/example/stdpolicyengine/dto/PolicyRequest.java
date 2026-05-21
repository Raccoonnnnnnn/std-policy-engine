package com.example.stdpolicyengine.dto;

import lombok.Data;

import java.util.List;

@Data
public class PolicyRequest {

    private String userId;
    private List<String> roles;
    private String resource;
    private String method;
    private String ip;
}