Feature: Login

Background: Common steps for all scenarios
	Given User launch the chrome browser
	When user navigate to the url "https://www.saucedemo.com/v1/"

Scenario: Verify that the login functionality with the valid credentials
	And User enter the valid username "standard_user"
	And User enter the valid password "secret_sauce"
	And User click on login button
	Then Page title should be "Swag Labs"
	And User click on menu button
	And User click on logout button
	Then Page title should be "Swag Labs" 
	And User close the browser
