package com.example.task_management.repository;
import com.example.task_management.entity.User;
import com.example.task_management.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTitleContainingIgnoreCase(String title);

    // Returns tasks of the logged-in user
    List<Task> findByUserUsername(String username);

    List<Task> findByUser(User user);

    Optional<Task> findByIdAndUser(Long id, User user);
}