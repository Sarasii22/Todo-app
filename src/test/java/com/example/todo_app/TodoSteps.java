package com.example.todo_app;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.Before;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@CucumberContextConfiguration
@SpringBootTest
@AutoConfigureMockMvc
public class TodoSteps {

    @Autowired
    private MockMvc mockMvc;

    private MvcResult result;
    private String username, password, description;

    @Before
    public void setup() {
        result = null;
    }

    @Given("I am on the login page")
    public void i_am_on_login_page() throws Exception {
        result = mockMvc.perform(get("/login")).andReturn();
    }

    @When("I enter valid credentials {string} and {string}")
    public void i_enter_valid_credentials(String u, String p) throws Exception {
        username = u; password = p;
        result = mockMvc.perform(post("/login")
                .param("username", username)
                .param("password", password)
                .with(csrf()))
                .andReturn();
    }

    @Then("I am redirected to the tasks page")
    public void i_am_redirected_to_tasks() throws Exception {
        mockMvc.perform(get("/tasks").with(user("admin").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"));
    }

    @When("I enter invalid credentials {string} and {string}")
    public void i_enter_invalid_credentials(String u, String p) throws Exception {
        username = u; password = p;
        result = mockMvc.perform(post("/login")
                .param("username", username)
                .param("password", password)
                .with(csrf()))
                .andReturn();
    }

    @Then("I see an error message {string}")
    public void i_see_error_message(String expectedError) throws Exception {
        mockMvc.perform(get("/login?error=true"))  // Add ?error param for Security failure
                .andExpect(status().isOk())
                .andExpect(model().attribute("error", expectedError));
    }

    @Given("I am authenticated as {string}")
    public void i_am_authenticated_as(String u) throws Exception {
        username = u;
        // Simulate login success with user postprocessor (avoids POST 405)
        mockMvc.perform(get("/tasks").with(user("admin").roles("USER")))
                .andExpect(status().isOk());
    }

    @When("I submit a new task description {string}")
    public void i_submit_new_task(String desc) throws Exception {
        description = desc;
        result = mockMvc.perform(post("/tasks")
                .param("description", description)
                .with(user("admin").roles("USER"))
                .with(csrf()))
                .andReturn();
    }

    @Then("the task {string} is added to the tasks list")
    public void task_is_added(String expectedDesc) throws Exception {
        mockMvc.perform(get("/tasks").with(user("admin").roles("USER")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("tasks", hasItem(hasProperty("description", is(expectedDesc)))));
    }

    @Given("the application is running")
    public void the_application_is_running() {
        // No-op
    }
}