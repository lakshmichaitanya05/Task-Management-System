package com.example.task_management.controller;

import com.example.task_management.dto.Taskdto;
import com.example.task_management.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public Taskdto createTask(@Valid @RequestBody Taskdto taskdto) {
        return taskService.createTask(taskdto);
    }

    @GetMapping
    public List<Taskdto> getAllTasks() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null) {
            System.out.println("Authentication Object: " + authentication);
            System.out.println("Authenticated User: " + authentication.getName());
            System.out.println("Authorities: " + authentication.getAuthorities());
            System.out.println("Principal: " + authentication.getPrincipal());
        } else {
            System.out.println("No Authentication Found!");
        }

        return taskService.getAllTasks();
    }

    @GetMapping("/paginated")
    public List<Taskdto> getTasksWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        return taskService.getTasksWithPagination(page, size, sortBy);
    }

    @GetMapping("/search")
    public List<Taskdto> searchTasks(@RequestParam String title) {
        return taskService.searchTasksByTitle(title);
    }

    @GetMapping("/{id}")
    public Taskdto getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Taskdto updateTask(@PathVariable Long id,
                              @Valid @RequestBody Taskdto taskDTO) {
        return taskService.updateTask(id, taskDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }
}