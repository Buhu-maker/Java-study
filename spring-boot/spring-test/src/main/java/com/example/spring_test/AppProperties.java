package com.example.spring_test;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public record AppProperties(String uvitani, int maxUkolu, Nahoda nahoda) {
    public record Nahoda(int max){}
}
