package com.sms.student_management.controller;

import com.sms.student_management.dto.*;
import com.sms.student_management.entity.User;
import com.sms.student_management.repository.UserRepository;
import com.sms.student_management.security.JwtUtil;
import com.sms.student_management.security.SecurityConfig;
import com.sms.student_management.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final UserService service;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;


    public AuthController(UserRepository repo,
                          UserService service,
                          PasswordEncoder encoder,
                          JwtUtil jwtUtil){
        this.repo=repo;
        this.service=service;
        this.encoder=encoder;
        this.jwtUtil=jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request){

        service.register(request.getUsername(),request.getPassword());

        return "User registered";
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody LoginRequest request){

        User user = repo.findByUsername(request.getUsername())
                .orElseThrow();

        if(encoder.matches(request.getPassword(), user.getPassword())){

            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

            return Map.of("token", token);
        }

        throw new RuntimeException("Invalid credentials");
    }
}