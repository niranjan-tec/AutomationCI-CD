@tag
Feature: Error validation

@tag2
Scenario Outline: Validating the logged error
 Given I landed on Ecommerce Page
 When  Logged in with username <name> and Password <password>
 Then  "Incorrect email or password." message is displayed
 
 
 Examples:
| name                      | password           | 
| niranjantest@gmail.com    | Test@@1234563232   | 