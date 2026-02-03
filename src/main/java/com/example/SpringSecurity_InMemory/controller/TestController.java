package com.example.SpringSecurity_InMemory.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/security")
public class TestController {

    @GetMapping("/")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public String test(){
        return "test";
    }

    @GetMapping("/getBalance")
    @PreAuthorize("hasRole('ADMIN')")
    public String getBalance(){
        return "Your account balance: 80000";
    }

    @GetMapping("/contactUs")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public String contactUs(){
        return "This is the contact us page";
    }

    @GetMapping("/aboutUs")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public String aboutUs(){
        return "This is the about us page";
    }

    @GetMapping("/transfer")
    @PreAuthorize("hasRole('USER')")
    public String transfer(){
        return "this is balance transfer page";
    }
}
