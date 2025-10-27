package com.example.demo.dto;

import com.example.demo.entity.*;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Role role;
}
