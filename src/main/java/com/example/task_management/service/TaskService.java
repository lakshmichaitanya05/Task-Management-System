package com.example.task_management.service;

import com.example.task_management.dto.Taskdto;
import com.example.task_management.entity.Task;
import com.example.task_management.exception.TaskNotFoundException;
import com.example.task_management.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;
import com.example.task_management.entity.User;
import com.example.task_management.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class TaskService {

    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    // Create Task
    // Create Task
    public Taskdto createTask(Taskdto taskDTO) {

        logger.info("Creating new task: {}", taskDTO.getTitle());

        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(taskDTO.getStatus());

        // Get logged-in user
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        System.out.println("Logged-in Username: " + username);
        System.out.println("Database User ID: " + user.getId());
        System.out.println("Database Username: " + user.getUsername());

        // Set user before saving
        task.setUser(user);

        // Save task
        Task savedTask = taskRepository.save(task);

        logger.info("Task created successfully with ID: {}", savedTask.getId());

        Taskdto response = new Taskdto();
        response.setId(savedTask.getId());
        response.setTitle(savedTask.getTitle());
        response.setDescription(savedTask.getDescription());
        response.setStatus(savedTask.getStatus());

        return response;
    }
    // Get All Tasks
    // Get All Tasks of Logged-in User
    public List<Taskdto> getAllTasks() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        logger.info("Fetching tasks for user: {}", username);

        List<Task> tasks = taskRepository.findByUser(user);

        List<Taskdto> taskDtos = new ArrayList<>();

        for (Task task : tasks) {

            Taskdto dto = new Taskdto();
            dto.setId(task.getId());
            dto.setTitle(task.getTitle());
            dto.setDescription(task.getDescription());
            dto.setStatus(task.getStatus());

            taskDtos.add(dto);
        }

        logger.info("Total tasks found: {}", taskDtos.size());

        return taskDtos;
    }
    // Get Task By ID
    public Taskdto getTaskById(Long id) {

        logger.info("Fetching task with ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + id));

        Taskdto dto = new Taskdto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());

        logger.info("Task found with ID: {}", id);

        return dto;
    }

    // Update Task
    // Update Task
    public Taskdto updateTask(Long id, Taskdto updatedTask) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = taskRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found or you are not authorized to update it"));

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setStatus(updatedTask.getStatus());

        Task savedTask = taskRepository.save(task);

        logger.info("Task updated successfully with ID: {}", savedTask.getId());

        Taskdto response = new Taskdto();
        response.setId(savedTask.getId());
        response.setTitle(savedTask.getTitle());
        response.setDescription(savedTask.getDescription());
        response.setStatus(savedTask.getStatus());

        return response;
    }
    // Delete Task
    public void deleteTask(Long id) {

        logger.info("Deleting task with ID: {}", id);

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with ID: " + id));

        taskRepository.delete(task);

        logger.info("Task deleted successfully with ID: {}", id);
    }

    public List<Taskdto> getTasksWithPagination(int page, int size, String sortBy) {

        logger.info("Fetching tasks with pagination. Page: {}, Size: {}, Sort By: {}", page, size, sortBy);

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Page<Task> taskPage = taskRepository.findAll(pageable);

        List<Taskdto> taskDtos = new ArrayList<>();

        for (Task task : taskPage.getContent()) {

            Taskdto dto = new Taskdto();
            dto.setId(task.getId());
            dto.setTitle(task.getTitle());
            dto.setDescription(task.getDescription());
            dto.setStatus(task.getStatus());

            taskDtos.add(dto);
        }

        logger.info("Returned {} tasks", taskDtos.size());

        return taskDtos;
    }

    // Search Tasks by Title
    public List<Taskdto> searchTasksByTitle(String title) {

        logger.info("Searching tasks with title: {}", title);

        List<Task> tasks = taskRepository.findByTitleContainingIgnoreCase(title);

        List<Taskdto> taskDtos = new ArrayList<>();

        for (Task task : tasks) {

            Taskdto dto = new Taskdto();
            dto.setId(task.getId());
            dto.setTitle(task.getTitle());
            dto.setDescription(task.getDescription());
            dto.setStatus(task.getStatus());

            taskDtos.add(dto);
        }

        logger.info("Found {} matching tasks", taskDtos.size());

        return taskDtos;
    }
}