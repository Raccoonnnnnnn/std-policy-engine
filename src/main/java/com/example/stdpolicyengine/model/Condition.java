package com.example.stdpolicyengine.model;

import lombok.Data;

import java.util.List;

@Data
public class Condition {

    private List<String> ipWhitelist;
    private TimeRange timeRange;
}
