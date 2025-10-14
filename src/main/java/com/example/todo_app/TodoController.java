package com.example.todo_app;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

@Controller
public class TodoController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";  // Redirect to login
    }

    @GetMapping("/login")
    public String login(Model model, HttpServletRequest request) {
        if (request.getParameter("error") != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        return "login";
    }


    
    @GetMapping("/tasks")
    public String tasks(Model model) {
        List<Task> tasks = taskRepository.findAll();
        model.addAttribute("tasks", tasks);
        return "tasks";  // Thymeleaf template
    }

    @PostMapping("/tasks")
    public String addTask(@RequestParam String description) {
        taskRepository.save(new Task(description));
        return "redirect:/tasks";
    }
}
