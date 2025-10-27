package com.example.demo.controllers;

import com.example.demo.dto.ProjectRequest;
import com.example.demo.dto.ProjectResponse;
import com.example.demo.services.ProjectService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kdevfull/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // ✅ Crear proyecto
    @PostMapping
    public ProjectResponse create(@RequestBody ProjectRequest req, Authentication auth) {
        return projectService.create(req, auth);
    }

    // ✅ Listar proyectos del usuario autenticado
    @GetMapping
    public List<ProjectResponse> getMyProjects(Authentication auth) {
        return projectService.getMyProjects(auth);
    }

    // ✅ Ver un proyecto por ID
    @GetMapping("/{id}")
    public ProjectResponse getById(@PathVariable Long id, Authentication auth) {
        return projectService.getById(id, auth);
    }

    // ✅ Actualizar proyecto
    @PutMapping("/{id}")
    public ProjectResponse update(@PathVariable Long id, @RequestBody ProjectRequest req, Authentication auth) {
        return projectService.update(id, req, auth);
    }

    // ✅ Eliminar proyecto
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication auth) {
        projectService.delete(id, auth);
    }
}
