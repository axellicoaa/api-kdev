package com.example.demo.dto;

import com.example.demo.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {
    @NotBlank
    private String title;

    private String description;

    @NotNull
    private TaskStatus status; // PENDING, IN_PROGRESS, DONE

    private LocalDate dueDate;

    @NotNull
    private Long projectId;

    private Long assignedTo; // opcional
}
