package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	
	@Before("@netBanking")
	public void netBankingSetUp() 
	{
		System.out.println("******************************************************************************");
		System.out.println("steup the database entries in netBanking dataBase");
	}
	
	@Before("@Mortgage")
	public void mortgageSetUp() {
		System.out.println("steup the database entries in mortgage dataBase");
	}

	@After
	public void tearDown() {
		System.out.println("clear the entries");
	}

	
	
	
	//Before > BackGround > scenario >After
}
