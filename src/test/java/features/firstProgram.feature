
Feature: Application Login

Background: 
Given steup the database entries
When launch the browser from config variables
And hit the home page url of banking site



@RegressionTest
Scenario: Admin Page Default Login

Given User is on Net Banking landing page
When User login into application with "admin" and password "1234"
Then Home Page is displayed
And cards are displayed

@MobileTest
Scenario: User Page Default Login

Given User is on Net Banking landing page
When User login into application with "user" and password 0987
Then Home Page is displayed
And cards are displayed

@SmokeTest @RegressionTest 
Scenario Outline: User Page Default Login

Given User is on Net Banking landing page
When User login into application with <Username> and password <Password>
Then Home Page is displayed
And cards are displayed

Examples:
	| Username | Password | 
	| debitUser | hello12 |
	| creditUser| hello13 |
	
	@SmokeTest
Scenario: Admin Page Default Sign up

Given User is on Net practice landing page
When User signup into application 
| Manjusha |
| Burange |
|	burangeManjusha@gmail.com |
|	7767029466 |
Then Home Page is displayed
And cards are displayed








