// com/example/demo/controller/UserController.java
package com.example.demo.controllers;

import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.models.User;
import com.example.demo.repositories.UsersRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users") // recuerda: el contexto global /kdevfull va en application.properties
@RequiredArgsConstructor
public class UsersController {
    private final UsersRepository userRepo;
    private final PasswordEncoder encoder;

    // Solo ADMIN por configuración de SecurityConfig o también con:
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public UserResponse create(@Valid @RequestBody UserRequest req) {
        var u = new User();
        u.setUsername(req.getUsername());
        u.setEmail(req.getEmail());
        u.setPassword(encoder.encode(req.getPassword())); // clave encriptada
        u.setRole(req.getRole());
        u = userRepo.save(u);

        var res = new UserResponse();
        res.setId(u.getId());
        res.setUsername(u.getUsername());
        res.setEmail(u.getEmail());
        res.setRole(u.getRole());
        return res;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<UserResponse> list() {
        return userRepo.findAll().stream().map(u -> {
            var r = new UserResponse();
            r.setId(u.getId());
            r.setUsername(u.getUsername());
            r.setEmail(u.getEmail());
            r.setRole(u.getRole());
            return r;
        }).toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public UserResponse get(@PathVariable Long id) {
        var u = userRepo.findById(id).orElseThrow();
        var r = new UserResponse();
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        r.setRole(u.getRole());
        return r;
    }
}
