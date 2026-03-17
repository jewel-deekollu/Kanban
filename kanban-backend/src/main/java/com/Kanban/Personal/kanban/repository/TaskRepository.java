package com.Kanban.Personal.kanban.repository;

import com.Kanban.Personal.kanban.entity.Task;
import com.Kanban.Personal.kanban.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    long countByCreatedAtBetween(LocalDateTime start, LocalDateTime end);

    long countByCompletedAtBetween(LocalDateTime start, LocalDateTime end);

}
