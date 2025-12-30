package executingtests;

import org.testng.annotations.Test;

public class Search {
	
	@Test(priority=1)
	public void searchWithValidProduct() {
		System.out.println("searchWithValidProduct-search");
	}
	
	@Test(priority=2)
	public void searchWithInvalidProduct() {
		System.out.println("searchWithInvalidProduct-search");
	}
	
	@Test(priority=3)
	public void searchWithoutProvidingAnyProduct() {
		System.out.println("searchWithoutProvidingAnyProduct-search");
	}
}



