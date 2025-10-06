@Test
Feature: Google Search

  Scenario: Search for ChatGPT on Google
  
    Given I open the browser
    When I navigate to "https://www.ChatGpt.com"
    And I search for "ChatGPT"
   # Then the page title should contain "ChatGPT"
