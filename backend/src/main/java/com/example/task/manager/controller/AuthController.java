package com.example.task.manager.controller;
import com.example.task.manager.security.JwtUtil;
import com.example.task.manager.dto.LoginResponse;
import com.example.task.manager.dto.LoginRequest;
import com.example.task.manager.dto.RegisterRequest;
import com.example.task.manager.entity.User;
import com.example.task.manager.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;
   private final JwtUtil jwtUtil;

public AuthController(
        AuthService authService,
        JwtUtil jwtUtil) {

    this.authService = authService;
    this.jwtUtil = jwtUtil;
} 
    

    @PostMapping("/signup")
    public User signup(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

   @PostMapping("/login")
public LoginResponse login(
        @RequestBody LoginRequest request) {

    User user =
            authService.login(request);

 String token =
        jwtUtil.generateToken(
                user.getEmail());

return new LoginResponse(
        token,
        user.getEmail(),
        user.getRole(),
        user.getName()
);
}
}