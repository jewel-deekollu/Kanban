package com.Kanban.Personal.kanban.controller;

import com.Kanban.Personal.kanban.entity.Task;
import com.Kanban.Personal.kanban.enums.TaskStatus;
import com.Kanban.Personal.kanban.service.Impl.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;



    // Create Task
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    // Get All Tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    // Update Task Status
    @PutMapping("/{id}/status")
    public Task updateTaskStatus(@PathVariable Long id,
                                 @RequestParam TaskStatus status) {

        return taskService.updateTaskStatus(id, status);
    }

    // Delete Task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

}