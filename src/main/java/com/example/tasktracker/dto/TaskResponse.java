package com.example.tasktracker.dto;

import com.example.tasktracker.models.Task;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter @Setter @AllArgsConstructor
public class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private boolean completed;
    private String username; // instead of embedding full User entity
}


