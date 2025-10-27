package com.example.demo.controllers;

import com.example.demo.dto.TaskRequest;
import com.example.demo.dto.TaskResponseId;
import com.example.demo.dto.TaskResponseName;
import com.example.demo.services.TaskService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kdevfull/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Crear tarea (IDs)
    @PostMapping("/ids")
    public TaskResponseId createTaskWithIds(@RequestBody TaskRequest req, Authentication auth) {
        return taskService.createTaskWithIds(req, auth);
    }

    // Crear tarea (Nombres)
    @PostMapping("/names")
    public TaskResponseName createTaskWithNames(@RequestBody TaskRequest req, Authentication auth) {
        return taskService.createTaskWithNames(req, auth);
    }

    // Listar tareas (IDs)
    @GetMapping("/ids")
    public List<TaskResponseId> getMyTasksWithIds(Authentication auth) {
        return taskService.getMyTasksWithIds(auth);
    }

    // Listar tareas (Nombres)
    @GetMapping("/names")
    public List<TaskResponseName> getMyTasksWithNames(Authentication auth) {
        return taskService.getMyTasksWithNames(auth);
    }

    // ✅ Actualizar tarea (IDs)
    @PutMapping("/ids/{id}")
    public TaskResponseId updateTaskWithIds(@PathVariable Long id, @RequestBody TaskRequest req, Authentication auth) {
        return taskService.updateTaskWithIds(id, req, auth);
    }

    // ✅ Actualizar tarea (Nombres)
    @PutMapping("/names/{id}")
    public TaskResponseName updateTaskWithNames(@PathVariable Long id, @RequestBody TaskRequest req,
            Authentication auth) {
        return taskService.updateTaskWithNames(id, req, auth);
    }

    // ✅ Eliminar tarea
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id, Authentication auth) {
        taskService.deleteTask(id, auth);
    }
}
