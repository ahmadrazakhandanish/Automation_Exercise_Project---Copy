Feature: Shopping Cart Management
  As a customer
  I want to manage my shopping cart
  So that I can proceed with checkout and purchase items

  Scenario: Test Case 11 - Verify Subscription in Cart Page
    Given I am on the cart page
    When I scroll down to the footer
    Then I should see "SUBSCRIPTION" section
    When I enter an email in the subscription field
    And I click the "Arrow" button
    Then I should see the message "You have been successfully subscribed!"

  Scenario: Test Case 12 - Add Products in Cart
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Products" button
    And I click on "Add to cart" button for the first product
    Then I should see a notification
    When I click on "Continue Shopping" button
    And I scroll up and click on "Products" menu
    And I scroll down and click on "Add to cart" button for the second product
    Then I should see a notification again
    When I click on the "Cart" button
    Then I should see both products in the cart with:
      | Field    | Expected       |
      | Name     | Displayed      |
      | Price    | Displayed      |
      | Quantity | Displayed      |
      | Total    | Displayed      |

  Scenario: Test Case 13 - Verify Product Quantity in Cart
    Given I have products in my cart
    When I verify the quantity of products
    Then the quantity should be correctly calculated

  Scenario: Test Case 14 - Place Order: Register While Checkout
    Given I have products in my cart
    When I click the "Checkout" button
    Then I should see the login/registration prompt
    When I click "Register" option
    And I complete the registration process
    Then I should proceed to checkout
    When I fill in the delivery details
    And I fill in the billing details
    And I add payment information
    And I click "Place Order" button
    Then I should see the order confirmation page

  Scenario: Test Case 15 - Place Order: Login Before Checkout
    Given I am logged in as an existing user
    And I have products in my cart
    When I click the "Checkout" button
    Then I should see the delivery address form pre-filled with my saved address
    When I fill in the billing details if different
    And I add payment information
    And I click "Place Order" button
    Then I should see the order confirmation page

