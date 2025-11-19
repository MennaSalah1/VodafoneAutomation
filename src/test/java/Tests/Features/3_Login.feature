Feature: Login functionality

  Background:
    Given User open Vodafone landingPage
    When User click on the HomePage button
    Then HomePage should be displayed
    When User clicks on Login link


  Scenario: Successful login with valid credentials
    When User enters mobile number
    And User enters password
    And User clicks on GoToMyAccount button
    Then User should navigate to Home Page successfully
