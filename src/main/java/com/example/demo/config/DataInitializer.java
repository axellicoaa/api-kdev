package com.example.demo.config;

import com.example.demo.entity.Role;
import com.example.demo.models.User;
import com.example.demo.repositories.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initDatabase(UsersRepository userRepo) {
        return args -> {
            // Si no existe un usuario admin, lo creamos
            if (userRepo.findByUsername("admin").isEmpty()) {
                User admin = User.builder()
                        .username("admin")
                        .email("admin@kdevfull.com")
                        .password(passwordEncoder.encode("admin123")) // contraseña encriptada
                        .role(Role.ADMIN)
                        .build();

                userRepo.save(admin);
                System.out.println("✅ Usuario ADMIN creado: username=admin, password=admin123");
            } else {
                System.out.println("ℹ️ Usuario ADMIN ya existe, no se crea otro.");
            }
        };
    }
}
