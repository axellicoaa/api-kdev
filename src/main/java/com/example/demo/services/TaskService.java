package com.example.demo.services;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponseId;
import com.example.demo.dto.TaskResponseName;
import com.example.demo.models.Project;
import com.example.demo.models.Task;
import com.example.demo.models.User;
import com.example.demo.repositories.ProjectRepository;
import com.example.demo.repositories.TaskRepository;
import com.example.demo.repositories.UsersRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepo;
    private final ProjectRepository projectRepo;
    private final UsersRepository userRepo;

    public TaskService(TaskRepository taskRepo, ProjectRepository projectRepo, UsersRepository userRepo) {
        this.taskRepo = taskRepo;
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
    }

    // Crear tarea y devolver con IDs
    public TaskResponseId createTaskWithIds(TaskRequest req, Authentication auth) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Project project = projectRepo.findById(req.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Task t = new Task();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        t.setStatus(req.getStatus());
        t.setDueDate(req.getDueDate());
        t.setCreatedAt(LocalDateTime.now());
        t.setAssignedTo(user);
        t.setProject(project);

        taskRepo.save(t);

        return new TaskResponseId(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getStatus(),
                t.getDueDate(),
                t.getCreatedAt(),
                project.getId(),
                user.getId());
    }

    // Crear tarea y devolver con nombres
public TaskResponseName createTaskWithNames(TaskRequest req, Authentication auth) {
    User user = userRepo.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));

    Project project = projectRepo.findById(req.getProjectId())
            .orElseThrow(() -> new RuntimeException("Project not found"));

    // 🚨 Validación: no permitir fechas pasadas
if (req.getDueDate().isBefore(LocalDate.now())) {
    throw new RuntimeException("La fecha de vencimiento no puede ser en el pasado");
}

    Task t = new Task();
    t.setTitle(req.getTitle());
    t.setDescription(req.getDescription());
    t.setStatus(req.getStatus());
    t.setDueDate(req.getDueDate());
    t.setCreatedAt(LocalDateTime.now());
    t.setAssignedTo(user);
    t.setProject(project);

    taskRepo.save(t);

    return new TaskResponseName(
            t.getId(),
            t.getTitle(),
            t.getDescription(),
            t.getStatus(),
            t.getDueDate(),
            t.getCreatedAt(),
            project.getName(),
            user.getUsername());
}


    // Listar tareas con IDs
    public List<TaskResponseId> getMyTasksWithIds(Authentication auth) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return taskRepo.findByAssignedTo(user)
                .stream()
                .map(t -> new TaskResponseId(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.getStatus(),
                        t.getDueDate(),
                        t.getCreatedAt(),
                        t.getProject().getId(),
                        user.getId()))
                .collect(Collectors.toList());
    }

    // Listar tareas con nombres
    public List<TaskResponseName> getMyTasksWithNames(Authentication auth) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        return taskRepo.findByAssignedTo(user)
                .stream()
                .map(t -> new TaskResponseName(
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.getStatus(),
                        t.getDueDate(),
                        t.getCreatedAt(),
                        t.getProject().getName(),
                        user.getUsername()))
                .collect(Collectors.toList());
    }

    // ✅ Actualizar tarea con IDs
    public TaskResponseId updateTaskWithIds(Long taskId, TaskRequest req, Authentication auth) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // Solo el usuario asignado puede actualizar su tarea
        if (!task.getAssignedTo().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para actualizar esta tarea");
        }
        if (req.getDueDate().isBefore(LocalDate.now())) {
    throw new RuntimeException("La fecha de vencimiento no puede ser en el pasado");
}

        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());
        task.setStatus(req.getStatus());
        task.setDueDate(req.getDueDate());
        taskRepo.save(task);

        return new TaskResponseId(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getProject().getId(),
                task.getAssignedTo().getId());
    }

    // ✅ Actualizar tarea con nombres
    public TaskResponseName updateTaskWithNames(Long taskId, TaskRequest req, Authentication auth) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getAssignedTo().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para actualizar esta tarea");
        }
        if (req.getDueDate().isBefore(LocalDate.now())) {
    throw new RuntimeException("La fecha de vencimiento no puede ser en el pasado");
}

        task.setTitle(req.getTitle());
        task.setDescription(req.getDescription());
        task.setStatus(req.getStatus());
        task.setDueDate(req.getDueDate());
        taskRepo.save(task);

        return new TaskResponseName(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getProject().getName(),
                task.getAssignedTo().getUsername());
    }

    // ✅ Eliminar tarea
    public void deleteTask(Long taskId, Authentication auth) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getAssignedTo().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para eliminar esta tarea");
        }

        taskRepo.delete(task);
    }
}
