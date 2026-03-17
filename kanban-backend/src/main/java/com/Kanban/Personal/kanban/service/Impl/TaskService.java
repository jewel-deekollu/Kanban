package com.Kanban.Personal.kanban.service.Impl;

import com.Kanban.Personal.kanban.entity.Task;
import com.Kanban.Personal.kanban.enums.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task updateTaskStatus(Long id, TaskStatus status);

    void deleteTask(Long id);

    String getTodayStats();
}
