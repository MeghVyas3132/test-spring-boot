package com.example.demo.controller;

import com.example.demo.model.Item;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/")
    public Map<String, Object> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "Test Spring Boot API");
        info.put("version", "1.0.0");
        info.put("status", "running");
        return info;
    }

    @GetMapping("/items")
    public List<Item> getItems() {
        return Arrays.asList(
            new Item(1L, "Item 1", "First test item"),
            new Item(2L, "Item 2", "Second test item"),
            new Item(3L, "Item 3", "Third test item")
        );
    }

    @GetMapping("/health")
    public Map<String, Object> getHealth() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", System.currentTimeMillis());
        return health;
    }
}