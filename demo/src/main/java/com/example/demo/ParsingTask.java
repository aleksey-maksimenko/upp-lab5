package com.example.demo;

import java.util.List;

public class ParsingTask {

    private final String taskId;
    private volatile TaskStatus status;
    private volatile List<CurrencyExchEntity> result;

    public ParsingTask(String taskId) {
        this.taskId = taskId;
        this.status = TaskStatus.IN_PROGRESS;
    }

    public String getTaskId() {
        return taskId;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public List<CurrencyExchEntity> getResult() {
        return result;
    }

    public void setResult(List<CurrencyExchEntity> result) {
        this.result = result;
    }
}
