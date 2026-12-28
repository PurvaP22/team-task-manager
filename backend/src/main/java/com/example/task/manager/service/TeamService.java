package com.example.task.manager.service;

import com.example.task.manager.dto.TeamRequest;
import com.example.task.manager.dto.TeamResponse;
import com.example.task.manager.entity.Team;
import com.example.task.manager.entity.User;
import com.example.task.manager.repository.TeamRepository;
import com.example.task.manager.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    public TeamService(
            TeamRepository teamRepository,
            UserRepository userRepository) {

        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TeamResponse createTeam(TeamRequest request) {

        if (teamRepository.existsByName(request.getName())) {
            throw new RuntimeException("Team name already exists");
        }

        Team team = new Team();
        team.setName(request.getName());
        team.setDescription(request.getDescription());

        Team savedTeam = teamRepository.save(team);

        if (request.getMemberIds() != null) {

            for (Long memberId : request.getMemberIds()) {

                User user = userRepository.findById(memberId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Member not found: " + memberId
                                )
                        );

                if (!"MEMBER".equalsIgnoreCase(user.getRole())) {
                    throw new RuntimeException(
                            "Only members can be assigned to a team"
                    );
                }

                user.setTeam(savedTeam);
                userRepository.save(user);
            }
        }

        return mapToResponse(savedTeam);
    }

    @Transactional(readOnly = true)
    public List<TeamResponse> getAllTeams() {

        return teamRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TeamResponse getMyTeam(String email) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        if (user.getTeam() == null) {
            throw new RuntimeException(
                    "You are not assigned to any team yet"
            );
        }

        return mapToResponse(user.getTeam());
    }

    private TeamResponse mapToResponse(Team team) {

        List<TeamResponse.MemberInfo> members =
                new ArrayList<>();

        for (User user : team.getMembers()) {

            members.add(
                    new TeamResponse.MemberInfo(
                            user.getId(),
                            user.getName(),
                            user.getEmail(),
                            user.getRole()
                    )
            );
        }

        return new TeamResponse(
                team.getId(),
                team.getName(),
                team.getDescription(),
                members
        );
    }
}