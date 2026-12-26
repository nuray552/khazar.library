package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/hello")
@Tag(name = "Hello", description = "Sample endpoints")
public class HelloController {

    @GetMapping
    @Operation(summary = "Say hello", description = "Returns a greeting for the given name")
    public Map<String, String> hello(@RequestParam(defaultValue = "World") String name) {
        return Map.of("message", "Hello, " + name + "!");
    }

    @GetMapping("/second")
    @Operation(summary = "Say hello (second)", description = "Second greeting endpoint")
    public Map<String, String> hello2(@RequestParam(defaultValue = "World") String name) {
        return Map.of("message", "Salam, " + name + "!");
    }
}