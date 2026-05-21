package com.example.stdpolicyengine.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PolicyResponse {
    private boolean allow;
    private String reason;
}
