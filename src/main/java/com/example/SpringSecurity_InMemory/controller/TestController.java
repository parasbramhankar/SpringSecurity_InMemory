package com.example.SpringSecurity_InMemory.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
public class TestController {

    @GetMapping("/getBalance")
    public String getBalance(){
        return "Your account balance: 80000";
    }

    @GetMapping("/contactUs")
    public String contactUs(){
        return "This is the contact us page";
    }

    @GetMapping("/aboutUs")
    public String aboutUs(){
        return "This is the about us page";
    }

    @GetMapping("/transfer")
    public String transfer(){
        return "this is balance transfer page";
    }
}
