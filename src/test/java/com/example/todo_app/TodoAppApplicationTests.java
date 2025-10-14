package com.example.todo_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;
import java.util.List;

import com.example.todo_app.Task;  // Adjust if package differs

@WebMvcTest(TodoController.class)  // Focus on controller layer for unit tests
class TodoAppApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskRepository taskRepository;  // Mock the dependency

    @Test
    void contextLoads() {
        // Basic context load test (keep existing)
    }
		

    // TDD Test for Core Feature 1: User Authentication (Login)
    // This test assumes login endpoint; it would fail initially without formLogin config
    @Test
    @WithMockUser(username = "admin", roles = {"USER"})  // Simulates authenticated user
    void testAuthenticatedAccessToTasks() throws Exception {
        // GIVEN: Mock user is authenticated
        // WHEN: Access /tasks
        // THEN: Should return tasks view without redirect/error
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"));
    }

    @Test
    void testUnauthenticatedAccessToTasksRedirectsToLogin() throws Exception {
        // GIVEN: No auth
        // WHEN: Access /tasks
        // THEN: Redirect to login (fails initially without security config)
        mockMvc.perform(get("/tasks"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    // TDD Tests for Core Feature 2: Task Management (Add and View Tasks)
    @Test
    @WithMockUser(username = "admin", roles = {"USER"})
    void testAddTaskSavesAndRedirects() throws Exception {
        // GIVEN: Mock repository to save a task
        Task mockTask = new Task("Test Task");
        when(taskRepository.save(any(Task.class))).thenReturn(mockTask);

        // WHEN: POST to /tasks with description
        // THEN: Redirect to /tasks (fails initially without POST mapping)
        mockMvc.perform(post("/tasks")
                        .param("description", "Test Task")
                        .with(csrf()))  // CSRF enabled by default in tests
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tasks"));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"USER"})
    void testViewTasksReturnsTaskList() throws Exception {
        // GIVEN: Mock repository with sample tasks
        Task task1 = new Task("Task 1");
        Task task2 = new Task("Task 2");
        when(taskRepository.findAll()).thenReturn(List.of(task1, task2));

        // WHEN: GET /tasks
        // THEN: Returns tasks view with model attribute (fails initially without GET mapping or model)
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"))
                .andExpect(model().attributeExists("tasks"))
                .andExpect(model().attribute("tasks", hasSize(2)));
    }
}