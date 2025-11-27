package com.example.todo.service;

import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public List<Task> getAllTasks() {

        return repo.findAll();
    }

    public Task createTask(Task task) {

        return repo.save(task);
    }

    public Task updateTask(Long id, Task updatedTask) {
        Task t = repo.findById(id).orElse(null);
        if (t != null) {
            t.setTitle(updatedTask.getTitle());
            return repo.save(t);
        }
        return null;
    }

    public void deleteTask(Long id) {
        repo.deleteById(id);
    }
}
