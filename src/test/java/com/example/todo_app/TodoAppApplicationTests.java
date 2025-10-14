package com.example.todo_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.anonymous;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.hasSize;
import java.util.List;
import org.springframework.http.MediaType;
import com.example.todo_app.Task;

@SpringBootTest  // Full context: Loads SecurityConfig, UserService, Thymeleaf, H2
@AutoConfigureMockMvc  // Enables MockMvc with full filters (redirects work)
class TodoAppApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskRepository taskRepository;  // Still mocks DB for isolation

    @Test
    void contextLoads() {
        // Basic context load test
    }

    // TDD Test for Core Feature 1: User Authentication (Login)
    @Test
    @WithMockUser(username = "admin", roles = {"USER"})
    void testAuthenticatedAccessToTasks() throws Exception {
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"));
    }

    @Test
    void testUnauthenticatedAccessToTasksRedirectsToLogin() throws Exception {
        mockMvc.perform(get("/tasks").with(anonymous()).accept(MediaType.TEXT_HTML))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("http://localhost/login"));  // Full URL match
    }

    // TDD Tests for Core Feature 2: Task Management
    @Test
    @WithMockUser(username = "admin", roles = {"USER"})
    void testAddTaskSavesAndRedirects() throws Exception {
        Task mockTask = new Task("Test Task");
        when(taskRepository.save(any(Task.class))).thenReturn(mockTask);

        mockMvc.perform(post("/tasks")
                        .param("description", "Test Task")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tasks"));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"USER"})
    void testViewTasksReturnsTaskList() throws Exception {
        Task task1 = new Task("Task 1");
        Task task2 = new Task("Task 2");
        when(taskRepository.findAll()).thenReturn(List.of(task1, task2));

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"))
                .andExpect(model().attributeExists("tasks"))
                .andExpect(model().attribute("tasks", hasSize(2)));
    }
}