Feature: Add multiple products to cart from Home and Search

  Background:
    Given User open Vodafone landingPage
    When User click on the HomePage button
    Then HomePage should be displayed
    When User clicks on Login link
    Then Login page should be displayed
    When User enters mobile number
    And User enters password
    And User clicks on GoToMyAccount button
    Then User should navigate to Home Page successfully

  Scenario: Add Product 1, Product 2, and Product from search to the cart
    # Add Product 1
    When User clicks on product 1 from Home Page
    Then Popup for product 1 should appear
    When User confirms adding product 1 from popup
    Then Product 1 should be added to the cart successfully

    # Add Product 2
    When User clicks on product 2 from Home Page
    Then Popup for product 2 should appear
    When User confirms adding product 2 from popup
    Then Product 2 should be added to the cart successfully

    # Add Product from search
    When User searches for an itemName
    And User selects the product from search results
    And User clicks on Add to Cart for the selected product
    Then Popup for the product should appear
    When User confirms adding product from popup
    Then Product should be added to the cart successfully

  # Cart verification
  When User navigates to the Cart page
  Then User should see all added products in the cart
  And Total price should be correct
