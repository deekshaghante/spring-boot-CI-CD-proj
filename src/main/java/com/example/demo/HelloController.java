package com.example.demo;

import org.springframework.web.bind.annotation.GetM                                apping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "Hello World from Spring Boot!";
    }
}
