package com.example.raspberrypiledexample.service;

import com.pi4j.Pi4J;
import com.pi4j.context.Context;
import com.pi4j.io.gpio.digital.DigitalOutput;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class LedService {
    private Context pi4j;
    private static final int PIN_LED = 22; // PIN 15 = BCM 22
    private DigitalOutput led;

    @PostConstruct
    private void setupComponents() {
        pi4j = Pi4J.newAutoContext();
        led = pi4j.digitalOutput().create(PIN_LED);
    }

    public void ledOn() {
        led.high();
    }

    public void ledOff() {
        led.low();
    }

    public String getStatus() {
        return led.state().toString();
    }
}
