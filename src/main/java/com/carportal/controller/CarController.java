package com.carportal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//http://localhost:8080/api/v1/car

@RestController
@RequestMapping("/api/v1/car")
public class CarController {

    @GetMapping
    public String getMessage(){
        return "Hello";
    }
}
