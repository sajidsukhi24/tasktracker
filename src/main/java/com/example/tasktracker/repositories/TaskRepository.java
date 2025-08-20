package com.example.tasktracker.repositories;

import com.example.tasktracker.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Page<Task> findByUserId(Long userId, Pageable pageable);

    Page<Task> findByUserIdAndDeletedFalse(Long userId, Pageable pageable);

    Page<Task> findByUserIdAndDeletedTrue(Long userId, Pageable pageable);
}
