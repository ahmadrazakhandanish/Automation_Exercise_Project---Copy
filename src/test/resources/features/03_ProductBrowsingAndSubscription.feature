Feature: Product Browsing and Filtering
  As a customer
  I want to browse and filter products
  So that I can find the products I'm interested in

  Scenario: Test Case 6 - Contact Us Form
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Contact Us" button
    Then I should see the "Contact Us Form" with fields
    When I fill in the contact form with:
      | Field   | Value                    |
      | Name    | John Doe                 |
      | Email   | john@example.com         |
      | Subject | Test Subject             |
      | Message | This is a test message   |
    And I upload a file
    And I click the "Submit" button
    Then I should see a success message

  Scenario: Test Case 7 - Verify Test Cases Page
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Test Cases" button
    Then I should see the "Test Cases" page
    And I should see a list of all test cases

  Scenario: Test Case 8 - Verify All Products and Product Details
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Products" button
    Then I should see all products displayed
    When I scroll through the products
    Then I should see "View Product" button on each product
    When I click on "View Product" button for the first product
    Then I should see the product details page with:
      | Field          | Expected     |
      | Product Name   | Displayed    |
      | Price          | Displayed    |
      | Description    | Displayed    |
      | Availability   | Displayed    |
      | Condition      | Displayed    |
      | Brand          | Displayed    |
      | Category       | Displayed    |
      | Quantity       | Displayed    |
      | Review Section | Displayed    |

  Scenario: Test Case 9 - Search Product
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Products" button
    And I enter "Tshirt" in the search box
    And I click the "Search" button
    Then I should see products related to "Tshirt"
    And the page title should contain "Searched Products"

  Scenario: Test Case 10 - Verify Subscription in Home Page
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I scroll down to the footer
    Then I should see "SUBSCRIPTION" section
    And I should see "Your email address" text field
    When I enter a valid email in the subscription field
    And I click the "Arrow" button
    Then I should see the message "You have been successfully subscribed!"

