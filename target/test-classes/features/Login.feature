Feature: Login functionality
@tag1
Scenario: Login with valid credentials

Given User is on login page
When User enters username and password
Then User should login successfully