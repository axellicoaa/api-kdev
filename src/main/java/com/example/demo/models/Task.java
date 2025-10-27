package com.example.demo.models;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.demo.entity.TaskStatus;

@Entity
@Table(name = "tasks")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING) // Guarda como texto: "PENDING", "IN_PROGRESS", "DONE"
    @Column(nullable=false)
    private TaskStatus status;

    private LocalDate dueDate;
    @Builder.Default
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Relación con Project
    @ManyToOne
    @JoinColumn(name="project_id", nullable=false)
    private Project project;

    // Relación con User (asignado)
    @ManyToOne
    @JoinColumn(name="assigned_to")
    private User assignedTo;
}
