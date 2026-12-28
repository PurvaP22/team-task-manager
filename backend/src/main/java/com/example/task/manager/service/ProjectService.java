package com.example.task.manager.service;

import com.example.task.manager.entity.Project;
import com.example.task.manager.exception.ResourceNotFoundException;
import com.example.task.manager.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(
            ProjectRepository projectRepository) {

        this.projectRepository = projectRepository;
    }

    public Project createProject(
            Project project) {

        return projectRepository.save(project);
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Project getProjectById(
            Long id) {

        return projectRepository
                .findById(id)
                .orElseThrow();
    }
   public Project completeProject(Long id) {

    Project project = projectRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Project not found"));

    project.setStatus("COMPLETED");

    return projectRepository.save(project);
}

public void deleteProject(Long id) {

    Project project = projectRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException("Project not found"));

    if (project.getTasks() != null &&
            !project.getTasks().isEmpty()) {

        throw new IllegalStateException(
                "Cannot delete a project that contains tasks"
        );
    }

    projectRepository.delete(project);
}

}