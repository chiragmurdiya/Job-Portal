package com.example.job_platfom.Controllers;


import com.example.job_platfom.DTO.AuthResponse;
import com.example.job_platfom.DTO.LoginRequest;
import com.example.job_platfom.DTO.RegisterRequest;
import com.example.job_platfom.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

     @Autowired
     private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.ok(authService.registerUser(registerRequest));

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {

        return ResponseEntity.ok(authService.loginUser(loginRequest));

    }


}
