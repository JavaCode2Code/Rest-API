package com.scjp.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SpringRest {

    @GetMapping
    public String hello(String string){
        return "Welcome Spring Rest!";
    }
}
