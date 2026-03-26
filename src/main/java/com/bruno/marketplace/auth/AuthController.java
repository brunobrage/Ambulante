package com.bruno.marketplace.auth;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login() {
        return "login ok";
    }

    @PostMapping("/register")
    public String register() {
        return "register ok";
    }
}
