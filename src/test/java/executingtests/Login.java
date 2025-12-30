package executingtests;

import org.testng.annotations.Test;

public class Login {


	@Test(priority=1)
	public void loginWithValidCredentials() {
		System.out.println("loginWithValidCredentials-login");
	}
	
	@Test(priority=2)
	public void loginWithValidEmailAndInvalidPassword() {
		System.out.println("loginWithValidEmailAndInvalidPassword-login");
	}
	
	@Test(priority=3)
	public void loginWithInValidEmailAndvalidPassword() {
		System.out.println("loginWithInValidEmailAndvalidPassword-login");
	}
	
	@Test(priority=4)
	public void loginWithInvalidCredentials() {
		System.out.println("loginWithInvalidCredentials-login");
	}
	
	@Test(priority=5)
	public void loginWithoutProvidingCredentials() {
		System.out.println("loginWithoutProvidingCredentials-login");
	}

}
