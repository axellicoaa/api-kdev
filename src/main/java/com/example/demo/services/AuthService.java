// com/example/demo/service/AuthService.java
package com.example.demo.services;

import com.example.demo.dto.*;
import com.example.demo.entity.Role;
import com.example.demo.models.User;
import com.example.demo.repositories.UsersRepository;
import com.example.demo.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authManager;
    private final JwtService jwt;
    private final UsersRepository userRepo;
    private final PasswordEncoder encoder;

    public JwtResponse login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        var user = userRepo.findByUsername(req.username()).orElseThrow();
        String token = jwt.generate(user.getUsername(), user.getRole());
        return new JwtResponse(token);
    }

    // Registro público: crea usuarios con rol USER
    public void register(RegisterRequest req) {
        if (userRepo.existsByUsername(req.username()))
            throw new RuntimeException("Username already exists");
        if (userRepo.existsByEmail(req.email()))
            throw new RuntimeException("Email already exists");

        var user = User.builder()
                .username(req.username())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role(Role.USER)
                .build();
        userRepo.save(user);
    }
}
