Feature: Advanced Product Features
  As a customer
  I want to use advanced product features
  So that I can find and purchase products more effectively

  Scenario: Test Case 16 - Place Order: Login Before Checkout with Custom Address
    Given I am logged in as an existing user
    And I have products in my cart
    When I click the "Checkout" button
    And I click "Create new address" option
    And I fill in a new delivery address
    And I click "Save address"
    Then the new address should be used for delivery

  Scenario: Test Case 17 - Remove Products From Cart
    Given I have multiple products in my cart
    When I click on "X" button for the first product
    Then the product should be removed from the cart
    And the cart total should be updated

  Scenario: Test Case 18 - View Category Products
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Women" category
    Then I should see all women products
    When I click on a subcategory like "Dress"
    Then I should see only "Dress" products
    And the page title should contain "Women - Dress Products"

  Scenario: Test Case 19 - View & Cart Brand Products
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I click on the "Products" button
    And I click on a brand like "Polo"
    Then I should see all "Polo" brand products
    And the page title should contain "Polo"
    When I add products to cart
    And I click the "Cart" button
    Then all selected products should be in the cart

  Scenario: Test Case 20 - Search Products and Verify Cart After Login
    Given I launch the browser and navigate to "http://automationexercise.com"
    When I search for a product
    And I add the product to cart
    And I proceed to checkout
    Then I should be asked to login or register
    When I login with my credentials
    Then my cart should still contain the product I selected
    And I should proceed to the checkout page

