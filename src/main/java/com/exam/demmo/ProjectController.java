package com.exam.demmo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProjectController {

    @GetMapping("/")
    public String home() {
        return "Spring Boot is running!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Abdul Hamid 👋";
    }
}
