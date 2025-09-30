Feature: Task Management
  Scenario: Add a new task
    Given I am a registered user
    When I add a task with title "Buy groceries"
    Then the task should be saved