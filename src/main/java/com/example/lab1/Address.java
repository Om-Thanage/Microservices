package com.example.lab1;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@ConfigurationProperties(prefix = "address")
@Data
public class Address {
    private String city;
    private String state;
    private String pin;
}
