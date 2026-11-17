package com.example.ForgeX.service;

import jakarta.servlet.http.HttpServletRequest;

public class CurrecnyDetectionService {

    public String detectCurrency(HttpServletRequest request) {
        String country = request.getHeader("CF-IPCountry");
        if (country == null || country.isBlank()) {
            return "USD";
        }
        if ("IN".equalsIgnoreCase(country.trim())) {
            return "INR";
        }
        return "USD";
    }
}
