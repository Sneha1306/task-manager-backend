package com.task_manager_api.demo.controller;

import com.task_manager_api.demo.dto.AuthResponse;
import com.task_manager_api.demo.entity.User;
import com.task_manager_api.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    AuthService authService;
    @PostMapping("/login")
    public AuthResponse login(@RequestBody User user){
        return authService.login(user);
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody User user){
        return authService.register(user);
    }
}
