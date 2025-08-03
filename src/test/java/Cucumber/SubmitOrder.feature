@tag
Feature: Purchase the order from E-commerce Website

Background:
Given I landed on Ecommerce Page

@tag2
Scenario Outline: Positive Test for Submiting the order
 Given Logged in with username <name> and Password <password>
 When  I add product <productName> to Cart
 And Checkout <productName> and submit the order
 Then "Thankyou for the order." message is displayed on ConfirmationPage
 
 
 Examples:
| name                      | password           | productName           |
| niranjantest@gmail.com    | Test@@12345        | ZARA COAT 3           |