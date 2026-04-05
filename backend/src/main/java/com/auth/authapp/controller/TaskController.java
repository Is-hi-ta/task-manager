package com.auth.authapp.controller;

import com.auth.authapp.model.Task;
import com.auth.authapp.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @PostMapping
    public Task addTask(@RequestBody Task task, Authentication auth) {
        String email = auth.getName();

        Task newTask = new Task(
                task.getTitle(),
                email,
                task.getCategory(),
                task.getDueDate(),
                task.getDescription());

        return taskRepository.save(newTask);
    }

    @GetMapping
    public List<Task> getTasks(Authentication auth) {
        String email = auth.getName();
        return taskRepository.findByUserEmail(email);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }

    @PutMapping("/{id}/complete")
    public Task markComplete(@PathVariable Long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setCompleted(true);
        return taskRepository.save(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updated) {

        Task task = taskRepository.findById(id).orElseThrow();

        task.setTitle(updated.getTitle());
        task.setCategory(updated.getCategory());
        task.setDueDate(updated.getDueDate());

        return taskRepository.save(task);
    }

    @GetMapping("/admin/user/{email}")
    public List<Task> getTasksByUser(@PathVariable String email) {
        return taskRepository.findByUserEmail(email);
    }
}