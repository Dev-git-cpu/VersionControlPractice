package com.pratice.VersionControl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("/")
    public String sayHello(){
        return "App is running";
    }

    @GetMapping("/login")
    public String login(){
        return "Login Successfully";
    }
}
