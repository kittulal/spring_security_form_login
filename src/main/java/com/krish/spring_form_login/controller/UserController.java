package com.krish.spring_form_login.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user/greet")
    public String greet() {
        return "Hello World!";
    }
}
