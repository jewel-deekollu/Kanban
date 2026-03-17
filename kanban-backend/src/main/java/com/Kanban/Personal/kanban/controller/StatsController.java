package com.Kanban.Personal.kanban.controller;

import com.Kanban.Personal.kanban.service.Impl.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stats")
@CrossOrigin
@RequiredArgsConstructor
public class StatsController {

    private final TaskService taskService;

    @GetMapping("/today")
    public String getTodayStats() {
        return taskService.getTodayStats();
    }
}