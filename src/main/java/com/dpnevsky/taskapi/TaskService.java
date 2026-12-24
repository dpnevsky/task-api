package com.dpnevsky.taskapi;

import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new LinkedHashMap<>();
    private long nextId = 1;

    public synchronized Task create(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title is required");
        }
        Task task = new Task(nextId++, title.strip(), false);
        tasks.put(task.id(), task);
        return task;
    }

    public synchronized List<Task> list() {
        return List.copyOf(tasks.values());
    }

    public synchronized Task complete(long id) {
        Task old = tasks.get(id);
        if (old == null) {
            throw new NoSuchElementException();
        }
        Task completed = new Task(id, old.title(), true);
        tasks.put(id, completed);
        return completed;
    }

    public synchronized void delete(long id) {
        if (tasks.remove(id) == null) {
            throw new NoSuchElementException();
        }
    }
}
