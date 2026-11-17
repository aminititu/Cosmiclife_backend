package com.example.ForgeX.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ForgeX.service.CurrecnyDetectionService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class DetectCountryCurrency {

    @Autowired
    private CurrecnyDetectionService currecnyDetectionService;

    @GetMapping("/public/detect/currency")
    public ResponseEntity<Map<String, String>> detectCurrenc(HttpServletRequest request) {
        String currency = currecnyDetectionService.detectCurrency(request);
        String symbol = currency.equals("INR") ? "₹" : "$";
        return ResponseEntity.ok(Map.of("currency", currency, "symbol", symbol));
    }

}
