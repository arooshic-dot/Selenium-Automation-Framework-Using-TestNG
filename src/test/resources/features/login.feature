Feature: Login Feature
@loginPage
  Scenario: Valid Login

    Given User launches browser
    When User opens application
    And User enters valid credentials
    Then User should login successfully

@TextBox
  Scenario: Adding value to text box
    Given User launches browser
    When User opens application
    And select the element Label
    Then close the browser
