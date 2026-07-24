package com.example.spring_security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest")
public class SecurityController {
    @GetMapping("/public")
    public String publicEndPoint(){
        return "This is public end_point";
    }
    @GetMapping("/admin")
    public String adminEndPoint(){
        return "This is admin end_point";
    }
    @GetMapping("/user")
    public String userEndPoint(){
        return "This is user end_point";
    }
}
