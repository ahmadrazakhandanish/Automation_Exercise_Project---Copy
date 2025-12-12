Feature: User Login
  As an existing user
  I want to login to my account
  So that I can access my profile and manage my account

  Scenario: Test Case 2 - Login User with correct email and password
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I verify that the home page is visible successfully
    And I click on the "Signup / Login" button
    Then I should see the "Login to your account" message
    When I enter correct email and password
    And I click the "Login" button
    Then I should be logged in as the registered user

  Scenario: Test Case 3 - Login User with incorrect email and password
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I verify that the home page is visible successfully
    And I click on the "Signup / Login" button
    Then I should see the "Login to your account" message
    When I enter incorrect email and password
    And I click the "Login" button
    Then I should see an error message "Your email or password is incorrect!"

  Scenario: Test Case 4 - Logout User
    Given I am logged in as an existing user
    When I click the "Logout" button
    Then I should be redirected to the login page
    And I should not see the logged-in user message

  Scenario: Test Case 5 - Register User with existing email
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Signup / Login" button
    And I enter a name and an email that already exists
    And I click the "Signup" button
    Then I should see an error message "Email Address already exist!"

