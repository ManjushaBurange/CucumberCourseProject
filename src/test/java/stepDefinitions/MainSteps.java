package stepDefinitions;

import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainSteps {
	

	@Given("User is on Net Banking landing page")
	public void user_is_on_net_banking_landing_page() {
	    System.out.println("User landed on net banking page");
	    
	}
	@Given("User is on practice landing page")
	public void practicePage() {
	    System.out.println("***************Practice Page*********************");
	    Assert.assertTrue(false);
	}
	
//	@When("User login into application with {string} and password {string}")
//	public void user_login_into_application_with_and_password(String userName, String passWord) {
//	    System.out.println("UserName: "+userName+"  and Password: "+passWord);
//	    
//	}
	
	//Regex pattern
	@When("^User login into application with (.+) and password (.+)$")
	public void user_login_into_application_with_and_password(String userName, String passWord) {
	    System.out.println("UserName: "+userName+" " +"and Password: "+passWord);
	    
	}
	
	@Then("Home Page is displayed")
	public void home_page_is_displayed() {
	    System.out.println("Home page is displayed");
	}
	@Then("cards are displayed")
	public void cards_are_displayed() {
	    System.out.println("cards are displayed");
	}
	
	@Given("User is on Net practice landing page")
	public void user_is_on_net_practice_landing_page() {
		System.out.println("User is on Net practice landing page");
		
	   
	}
	@When("User signup into application")
	public void user_signup_into_application(List<String> data) {
	    System.out.println(data.get(0));
	    System.out.println(data.get(1));
	    System.out.println(data.get(2));
	    System.out.println(data.get(3));
	    
	}
	
	@Given("steup the database entries")
	public void steupEntries() {
		System.out.println("*********************");
		System.out.println("steup the database entries");
	}
	
	@When("launch the browser from config variables")
	public void launchBrowser() {
		System.out.println("###########");
		System.out.println("launch the browser from config variables");
	}

	@When("hit the home page url of banking site")
	public void hitURL() {
		System.out.println("&&&&&&&&&&&");
		System.out.println("hit the home page url of banking site");
	}
}