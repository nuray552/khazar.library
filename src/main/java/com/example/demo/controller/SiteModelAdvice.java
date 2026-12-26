package com.example.demo.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class SiteModelAdvice {
    @ModelAttribute("siteName")
    public String siteName() { return "Khazar Library"; }
}
