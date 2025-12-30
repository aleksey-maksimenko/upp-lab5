package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/parse")
public class ParsingController {

    private final ParsingTaskService taskService;

    public ParsingController(ParsingTaskService taskService) {
        this.taskService = taskService;
    }
    // запуск асинхронной задачи
    @PostMapping("/start")
    public Map<String, String> start() {
        String taskId = taskService.startTask();
        Map<String, String> response = new HashMap<>();
        response.put("taskId", taskId);
        return response;
    }
    // polling-эндпоинт для проверки статуса
    @GetMapping("/status")
    public Map<String, Object> status(@RequestParam String taskId) {
        ParsingTask task = taskService.getTask(taskId);
        Map<String, Object> response = new HashMap<>();
        response.put("status", task.getStatus().name());
        if (task.getStatus() == TaskStatus.DONE) {
            response.put("result", task.getResult());
        }
        return response;
    }
}
