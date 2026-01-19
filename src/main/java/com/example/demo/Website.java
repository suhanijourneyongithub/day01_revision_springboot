package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Website {
    @GetMapping("/")
    public String greetings() {
        return "hello there welcome to our website";
    }
    @GetMapping("/home")
    public String home(){
        return "this is a home page";
    }
    @GetMapping("/about")
    public String about(){
        return "this is our about page";
    }

}
