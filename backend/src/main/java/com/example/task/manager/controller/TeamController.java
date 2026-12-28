package com.example.task.manager.controller;

import com.example.task.manager.dto.TeamRequest;
import com.example.task.manager.dto.TeamResponse;
import com.example.task.manager.service.TeamService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {

    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    // Admin creates a team and assigns members
    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<TeamResponse> createTeam(
            @RequestBody TeamRequest request) {

        TeamResponse response = teamService.createTeam(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Admin views all teams
    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<TeamResponse> getAllTeams() {
        return teamService.getAllTeams();
    }

    // Logged-in member views their own team
    @GetMapping("/my-team")
    public TeamResponse getMyTeam(Authentication authentication) {

        return teamService.getMyTeam(authentication.getName());
    }
}
