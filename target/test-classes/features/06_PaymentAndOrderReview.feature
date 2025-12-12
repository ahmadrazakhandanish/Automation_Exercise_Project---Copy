Feature: Payment and Order Review
  As a customer
  I want to review and pay for my orders
  So that I can successfully complete my purchase

  Scenario: Test Case 21 - Add Review on Product
    Given I am logged in as an existing user
    And I have previously purchased a product
    When I click on the "Products" button
    And I click "View Product" for a previously purchased item
    Then I should see the "Write Your Review" section
    When I enter review name as "John Doe"
    And I enter review email as "john@example.com"
    And I enter review text as "Great product!"
    And I click the "Submit" button
    Then I should see the message "Thank you for your review"

  Scenario: Test Case 22 - Download Invoice after purchase
    Given I have placed an order
    When I navigate to my account
    And I click on the "Download Invoice" button
    Then an invoice PDF should be downloaded
    And the invoice should contain order details

  Scenario: Test Case 23 - Verify Address Details in Checkout Page
    Given I am logged in and have products in my cart
    When I proceed to checkout
    Then I should see my saved delivery address
    And I should see the delivery address with correct details:
      | Field       | Status    |
      | Name        | Visible   |
      | Address     | Visible   |
      | Country     | Visible   |
      | State       | Visible   |
      | City        | Visible   |
      | Zipcode     | Visible   |

  Scenario: Test Case 24 - Download Invoice for product order
    Given I have placed an order using a product purchase
    When I go to my account section
    And I click "View Order" for a specific order
    And I click the "Download Invoice" button
    Then the invoice should be downloaded successfully

  Scenario: Test Case 25 - Verify Scroll Up using 'Arrow' button
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I scroll down to the bottom of the page
    And I click the "Arrow" button to scroll up
    Then I should be scrolled to the top of the page
    And I should see the "Full-Fledged practice website for Automation Engineers" text

  Scenario: Test Case 26 - Verify Scroll Up on Product Page
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Products" button
    And I scroll down to view all products
    And I click "View Product" for a product
    And I scroll down on the product details page
    And I click the "Arrow" button to scroll up
    Then I should be scrolled to the top of the product details page

