package com.example.Draco.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConsumerTestController {

    @GetMapping("/consumer/test")
    public String test() {
        return "Kafka consumer is up and listening!";
    }
}
