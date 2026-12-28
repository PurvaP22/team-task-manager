package com.example.task.manager.controller;

import com.example.task.manager.dto.MemberWorkloadResponse;
import com.example.task.manager.service.UserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/members")
    public List<MemberWorkloadResponse> getMembers() {
        return userService.getMembers();
    }
}