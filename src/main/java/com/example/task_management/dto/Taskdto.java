package com.example.task_management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Taskdto {

    private Long id;

    @NotBlank(message = "Title cannot be empty")
    private String title;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    @NotBlank(message = "Status cannot be empty")
    private String status;
}