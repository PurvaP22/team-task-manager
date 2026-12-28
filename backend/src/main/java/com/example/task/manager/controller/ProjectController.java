package com.example.task.manager.controller;

import com.example.task.manager.entity.Project;
import com.example.task.manager.service.ProjectService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
@CrossOrigin("*")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(
            ProjectService projectService) {

        this.projectService =
                projectService;
    }

    @PostMapping
    public Project createProject(
            @RequestBody Project project) {

        return projectService
                .createProject(project);
    }

    @GetMapping
    public List<Project> getAllProjects() {

        return projectService
                .getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProject(
            @PathVariable Long id) {

        return projectService
                .getProjectById(id);
    }
  @PutMapping("/{id}/complete")
public Project completeProject(@PathVariable Long id) {
    return projectService.completeProject(id);
}

@DeleteMapping("/{id}")
public void deleteProject(@PathVariable Long id) {
    projectService.deleteProject(id);
}
}