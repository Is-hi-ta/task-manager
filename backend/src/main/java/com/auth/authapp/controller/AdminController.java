package com.auth.authapp.controller;

import com.auth.authapp.model.Task;
import com.auth.authapp.model.User;
import com.auth.authapp.repository.TaskRepository;
import com.auth.authapp.repository.UserRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    AdminController(UserRepository userRepository, TaskRepository taskRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Admin dashboard";
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted";
    }

    @DeleteMapping("/user/{id}")
    public String deleteUserByAdmin(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "User deleted by admin!";
    }

    @GetMapping("/admin/all")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
