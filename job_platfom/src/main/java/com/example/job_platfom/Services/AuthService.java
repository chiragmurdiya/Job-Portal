package com.example.job_platfom.Services;

import com.example.job_platfom.DTO.AuthResponse;
import com.example.job_platfom.DTO.LoginRequest;
import com.example.job_platfom.DTO.RegisterRequest;
import com.example.job_platfom.Entity.User;
import com.example.job_platfom.Repositories.UserRepository;
import com.example.job_platfom.Security.JWTUtil;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTUtil jwtUtil;


    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private  AuthenticationManager authenticationManager;

    public AuthResponse registerUser(RegisterRequest request) {
        var user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);
        var token = jwtUtil.generateToken(Map.of("role", user.getRole()), user);

        return AuthResponse.builder()
                .token(token)
                .role(user.getRole())
                .message("User registered successfully")
                .build();

    }
    public AuthResponse loginUser(LoginRequest request){
       authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));

        var token = jwtUtil.generateToken(Map.of("role", user.getRole()), user);
        return AuthResponse.builder()
                .token(token)
                .role(user.getRole())
                .message("Login successful")
                .build();
    }

}
