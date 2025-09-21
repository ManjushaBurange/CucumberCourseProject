
Feature: Application Login

Background: 
When launch the browser from config variables
And hit the home page url of banking site

# Before > BackGround > scenario >After

@RegressionTest @netBanking
Scenario: User Page Default Login

Given User is on Net Banking landing page
When User login into application with "user" and password "1234"
Then Home Page is displayed
And cards are displayed

@SmokeTest @RegressionTest @Mortgage
Scenario Outline: Mortgage User Page Default Login

Given User is on Net Banking landing page
When User login into application with "user" and password 0987
Then Home Page is displayed
And cards are displayed

Examples:
	| Username | Password | 
	| debitUser | hello12 |
	| creditUser| hello13 |