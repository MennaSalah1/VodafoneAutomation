
Feature: Navigate to Login Page from HomePage

  Background:
    Given User open Vodafone landingPage
    When User click on the HomePage button
    Then HomePage should be displayed

  Scenario: Navigate to Login Page
    When User clicks on Login link
    Then Login page should be displayed
