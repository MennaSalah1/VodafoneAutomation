
    Feature: Open Vodafone landingPage

      Scenario: User open landingPage and navigate to homepage
        Given User open Vodafone landingPage
        When User click on the HomePage button
        Then HomePage should be displayed
