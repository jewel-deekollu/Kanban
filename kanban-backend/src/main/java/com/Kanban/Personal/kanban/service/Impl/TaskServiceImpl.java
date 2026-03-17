package com.Kanban.Personal.kanban.service.Impl;

import com.Kanban.Personal.kanban.entity.Task;
import com.Kanban.Personal.kanban.enums.TaskStatus;
import com.Kanban.Personal.kanban.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{

        private final TaskRepository taskRepository;

        @Override
        public Task createTask(Task task) {
            task.setCreatedAt(LocalDateTime.now());
            task.setStatus(TaskStatus.TODO);
            return taskRepository.save(task);
        }

        @Override
        public List<Task> getAllTasks() {
            return taskRepository.findAll();
        }

        @Override
        public Task updateTaskStatus(Long id, TaskStatus status) {

            Task task = taskRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found"));

            task.setStatus(status);

            if(status == TaskStatus.COMPLETED){
                task.setCompletedAt(LocalDateTime.now());
            }

            return taskRepository.save(task);
        }

        @Override
        public void deleteTask(Long id) {
            taskRepository.deleteById(id);
        }

        @Override
        public String getTodayStats() {

            LocalDate today = LocalDate.now();

            LocalDateTime start = today.atStartOfDay();
            LocalDateTime end = today.atTime(23,59,59);

            long total = taskRepository.countByCreatedAtBetween(start, end);
            long completed = taskRepository.countByCompletedAtBetween(start, end);

            double efficiency = 0;

            if(total != 0){
                efficiency = ((double) completed / total) * 100;
            }

            return "Total Tasks: " + total +
                    " Completed: " + completed +
                    " Efficiency: " + efficiency + "%";
        }

}

