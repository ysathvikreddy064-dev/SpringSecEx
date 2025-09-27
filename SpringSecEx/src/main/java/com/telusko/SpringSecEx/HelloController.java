package com.telusko.SpringSecEx;

import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class HelloController {

    @GetMapping("/")
    public String greet(HttpServletRequest request){
        return "WELCOME TO TELUSKO " + request.getSession().getId();
    }

}
