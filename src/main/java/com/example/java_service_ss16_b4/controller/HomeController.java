package com.example.java_service_ss16_b4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Home";
    }

    @GetMapping("/user")
    public String user() {
        return "User Area";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Admin Area";
    }
}