Feature: To-Do App User Management
  As a user, I want to authenticate securely so that I can access my tasks.
  As a user, I want to add a new task so that I can track my work.

  Background:  # Shared setup for all scenarios
    Given the application is running

  Scenario: Successful login redirects to tasks page
    Given I am on the login page
    When I enter valid credentials "admin" and "password"
    Then I am redirected to the tasks page

  Scenario: Invalid login shows error on login page
    Given I am on the login page
    When I enter invalid credentials "wrong" and "wrong"
    Then I see an error message "Invalid username or password"

  Scenario: Add a new task to the list
    Given I am authenticated as "admin"
    When I submit a new task description "Buy milk"
    Then the task "Buy milk" is added to the tasks list