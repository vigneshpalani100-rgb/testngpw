package executingtests;

import org.testng.annotations.Test;

public class Register {
	
	@Test(priority=1)
	public void registerWithMandatoryfields() {
		
		System.out.println("registerWithMandatoryfields-Register");
	}
	
	@Test(priority=2)
	public void registerWithAllFields() {
		
		System.out.println("registerWithAllFields-Register");
	}
	
	@Test(priority=3)
	public void registerWithoutProvidingAnyFields() {
		
		System.out.println("registerWithoutProvidingAnyFields-Register");
	}
	
	@Test(priority=4)
	public void registerDuplicateAccount() {
		
		System.out.println("registerDuplicateAccount-Register");
	}
}


