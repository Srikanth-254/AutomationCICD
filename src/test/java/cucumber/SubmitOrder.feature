@tag
Feature: Purchase the order from Ecom website
	I want to use this template for my feature file
	
	Background:
	Given I landed on Ecommerce Page
	
	@tag2
	Scenario Outline: Positive test of submitting the order
	
		Given logged in with username <name> and <password>
		When I add product <productName> to Cart
		And Checkout <productName> and submit the order
		Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

		Examples:
			|name 				| password 	| productName |
			|Shree14@gmail.com	| Sweety@25 	| ZARA COAT 3 |