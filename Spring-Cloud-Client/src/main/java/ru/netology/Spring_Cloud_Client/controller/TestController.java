package ru.netology.Spring_Cloud_Client.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class TestController {

    @Value("${active.profiles}")
    private String fromConfigurations;

    @GetMapping
    public String get() {
        return fromConfigurations;
    }
}
