package com.taskflow.service;

import com.taskflow.model.Task;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final List<Task> tasks = new ArrayList<>();

    public TaskService() {
        tasks.add(new Task(
            1L,
            "Learn Spring Boot",
            "Develop REST APIs",
            "IN_PROGRESS"
        ));

        tasks.add(new Task(
            2L,
            "Learn Docker",
            "Containerize TaskFlow",
            "PENDING"
        ));
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task createTask(Task task) {
        task.setId((long) tasks.size() + 1);
        tasks.add(task);
        return task;
    }
}