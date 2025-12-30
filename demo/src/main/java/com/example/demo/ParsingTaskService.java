package com.example.demo;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;

@Service
public class ParsingTaskService {

    private final CurrencyQueryService queryService;
    private final SimpMessagingTemplate messagingTemplate;

    private final Map<String, ParsingTask> tasks = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public ParsingTaskService(CurrencyQueryService queryService,
                              SimpMessagingTemplate messagingTemplate) {
        this.queryService = queryService;
        this.messagingTemplate = messagingTemplate;
    }

    public String startTask() {
        String taskId = UUID.randomUUID().toString();
        ParsingTask task = new ParsingTask(taskId);
        tasks.put(taskId, task);
        executor.submit(() -> {
            try {
                Thread.sleep(5000); // имитация долгой обработки
                //Thread.sleep(100);
                List<CurrencyExchEntity> data =
                        queryService.query(LocalDate.now(), null, "code", true);
                task.setResult(data);
                task.setStatus(TaskStatus.DONE);
                // WebSocket push
                messagingTemplate.convertAndSend(
                        "/topic/parse/" + taskId,
                        data
                );
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        return taskId;
    }

    public ParsingTask getTask(String taskId) {
        return tasks.get(taskId);
    }
}
