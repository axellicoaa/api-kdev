package com.example.demo.services;

import com.example.demo.dto.ProjectRequest;
import com.example.demo.dto.ProjectResponse;
import com.example.demo.models.Project;
import com.example.demo.models.User;
import com.example.demo.repositories.ProjectRepository;
import com.example.demo.repositories.UsersRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final ProjectRepository projectRepo;
    private final UsersRepository userRepo;

    public ProjectService(ProjectRepository projectRepo, UsersRepository userRepo) {
        this.projectRepo = projectRepo;
        this.userRepo = userRepo;
    }

    // ✅ Crear un proyecto
    public ProjectResponse create(ProjectRequest req, Authentication auth) {
        User owner = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Project p = new Project();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setCreatedAt(LocalDateTime.now());
        p.setOwner(owner);

        projectRepo.save(p);

        return new ProjectResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getCreatedAt(),
                owner.getId());
    }

    // ✅ Listar proyectos del usuario autenticado
    public List<ProjectResponse> getMyProjects(Authentication auth) {
        User owner = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return projectRepo.findByOwner(owner)
                .stream()
                .map(p -> new ProjectResponse(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getCreatedAt(),
                        owner.getId()))
                .collect(Collectors.toList());
    }

    // ✅ Ver un proyecto específico
    public ProjectResponse getById(Long id, Authentication auth) {
        Project p = projectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));

        if (!p.getOwner().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para ver este proyecto");
        }

        return new ProjectResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getCreatedAt(),
                p.getOwner().getId());
    }

    // ✅ Editar un proyecto
    public ProjectResponse update(Long id, ProjectRequest req, Authentication auth) {
        Project p = projectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));

        if (!p.getOwner().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para editar este proyecto");
        }

        p.setName(req.getName());
        p.setDescription(req.getDescription());
        projectRepo.save(p);

        return new ProjectResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getCreatedAt(),
                p.getOwner().getId());
    }

    // ✅ Eliminar un proyecto
    public void delete(Long id, Authentication auth) {
        Project p = projectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));

        if (!p.getOwner().getUsername().equals(auth.getName())) {
            throw new RuntimeException("No tienes permiso para eliminar este proyecto");
        }

        projectRepo.delete(p);
    }
}
