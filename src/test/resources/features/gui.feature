Feature: GUI Elements Testing

  Scenario: Fill and submit the form
    Given User opens the application
    When User enters name "John"
    And User enters email "john@test.com"
    And User enters phone "5555555555"
    And User enters address "Pune, India"
    And User submits the form
    Then Page title should contain "Automation"

  Scenario: Select male radio button
    Given User opens the application
    When User selects Male radio button
    Then Male radio button should be selected

  Scenario: Select Sunday and Monday checkboxes
    Given User opens the application
    When User selects Sunday and Monday checkboxes
    Then Sunday and Monday should be selected

  Scenario: Select a country from dropdown
    Given User opens the application
    When User selects country "India"
    Then Selected country should be "India"

  Scenario: Select a color from dropdown
    Given User opens the application
    When User selects color "Blue"
    Then Selected color should be "Blue"

  Scenario: Select animals from multi-select list
    Given User opens the application
    When User selects animals "Cat" and "Dog"
    Then Selected animals should include "Cat" and "Dog"

  Scenario: Enter a date in datepicker
    Given User opens the application
    When User enters date "09/01/2025"
    Then Date field should have "09/01/2025"
