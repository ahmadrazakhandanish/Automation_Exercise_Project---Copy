Feature: User Registration
  As a new user
  I want to register an account on the website
  So that I can access the platform

  Scenario: Test Case 1 - Register User
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I verify that the home page is visible successfully
    And I click on the "Signup / Login" button
    Then I should see the "New User Signup!" message
    When I enter name and email address
    And I click the "Signup" button
    Then I should see the "ENTER ACCOUNT INFORMATION" section
    When I fill in the registration details:
      | Field                                    | Value          |
      | Title                                    | Mr             |
      | Password                                 | TestPass123    |
      | Date of birth                            | 01/01/1990     |
    And I select "Sign up for our newsletter!" checkbox
    And I select "Receive special offers from our partners!" checkbox
    And I fill in the address details:
      | Field       | Value           |
      | FirstName   | John            |
      | LastName    | Doe             |
      | Company     | TestCompany     |
      | Address     | 123 Main St     |
      | Address2    | Suite 100       |
      | Country     | United States   |
      | State       | California      |
      | City        | San Francisco   |
      | Zipcode     | 94105           |
      | Mobile      | 5551234567      |
    And I click the "Create Account" button
    Then I should see the "ACCOUNT CREATED!" message
    When I click the "Continue" button
    Then I should be logged in as "John Doe"
    When I click the "Delete Account" button
    Then I should see the "ACCOUNT DELETED!" message

