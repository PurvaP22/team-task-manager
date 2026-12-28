package com.example.task.manager.dto;

public class MemberWorkloadResponse {

    private Long id;
    private String name;
    private String email;
    private long totalTasks;
    private long completedTasks;

    public MemberWorkloadResponse() {
    }

    public MemberWorkloadResponse(
            Long id,
            String name,
            String email,
            long totalTasks,
            long completedTasks) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public long getTotalTasks() {
        return totalTasks;
    }

    public long getCompletedTasks() {
        return completedTasks;
    }
}