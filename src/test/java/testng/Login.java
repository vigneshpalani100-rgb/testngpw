package testng;

import org.testng.annotations.Test;

public class Login {

	
	@Test(groups= {"smoke"})
	public void loginwithValidCredentials() {
	
	System.out.println("loginwithValidCredentials- login-smoke");
	}
	
	
	@Test(groups= {"sanity"})
	public void loginwithValidEmailAndInvalidpassword() {
	
	System.out.println("loginwithValidEmailAndInvalidpassword- login-sanity");
	}

	
	@Test(groups= {"sanity"})
	public void loginwithInvalidEmailAndvalidpassword() {
	
	System.out.println("loginwithInvalidEmailAndvalidpassword- login-sanity");
	}
	
	@Test(groups= {"smoke"})
	public void loginwithInvalidCredentials() {
	
	System.out.println("loginwithInvalidCredentials- login-smoke");
	}
	
	@Test(groups= {"regression"})
	public void loginwithoutProvidingCredentials() {
	
		int a=5/0;
	System.out.println("loginwithoutProvidingCredentials- login-regression");
	}
	
	@Test(dependsOnGroups= {"smoke","sanity","regression"},alwaysRun=true)
	public void aloginwithoutUsingMouseandbykeyboardkeys() {
	
	System.out.println("aloginwithoutusingMouseandbykeyboardkeys- login");
	}
}


