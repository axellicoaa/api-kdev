// TaskRepository.java
package com.example.demo.repositories;

import com.example.demo.models.Task;
import com.example.demo.models.User;
import com.example.demo.models.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAssignedTo(User user);

    List<Task> findByProject(Project project);
}
