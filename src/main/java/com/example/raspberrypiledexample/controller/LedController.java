package com.example.raspberrypiledexample.controller;

import com.example.raspberrypiledexample.service.LedService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/led")
@RequiredArgsConstructor
public class LedController {
    private final LedService ledService;

    @GetMapping("/on")
    public String ledOn() {
        ledService.ledOn();
        return "LED is ON";
    }

    @GetMapping("/off")
    public String ledOff() {
        ledService.ledOff();
        return "LED is OFF";
    }

    @GetMapping("/status")
    public String ledStatus() {
        return ledService.getStatus();
    }
}
