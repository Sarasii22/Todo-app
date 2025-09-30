package com.example.todoapp.controller;

import com.example.todoapp.model.Task;
import com.example.todoapp.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TaskController {
    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String listTasks(Model model) {
        return "tasks";
    }

    @GetMapping("/tasks/add")
    public String showAddTaskForm(Model model) {
        model.addAttribute("task", new Task());
        return "add-task";
    }

    @PostMapping("/tasks/add")
    public String addTask(Task task, Model model) {
        // For now, assume a logged-in user with ID "userId" (replace with auth later)
        String userId = "userId";
        taskService.addTask(task.getTitle(), userId);
        return "redirect:/tasks"; // Redirect to tasks page after adding
    }
}