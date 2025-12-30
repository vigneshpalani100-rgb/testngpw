package amazon;

	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
	import org.testng.annotations.*;
	import io.github.bonigarcia.wdm.WebDriverManager;

	import java.time.Duration;

	public class Amazontest {
	    WebDriver driver;
	    Actions actions;

	    @BeforeClass
	    public void setup() {
	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();
	        actions = new Actions(driver);
	        driver.get("https://www.amazon.com/");
	    }

	    @Test(priority = 1)
	    public void login() throws InterruptedException {
	    	
	    	driver.findElement(By.linkText("Your Account")).click();
	    	driver.findElement(By.id("nav-link-accountList-nav-line-1")).click();
//	    	driver.findElement(By.xpath("//span[text()='Sign in']")).click();
	    	driver.findElement(By.name("email")).sendKeys("9840115817");
	    	// Click on the country code dropdown
	    	WebElement dropdownElement = driver.findElement(By.xpath("//span[contains(@class,'a-dropdown-prompt')]"));
	    	dropdownElement.click();
	    	Thread.sleep(2000); // wait for dropdown options to open (replace with WebDriverWait in real tests)

	    	// Now select your country code (example: IN +91)
	    	WebElement option = driver.findElement(By.xpath("//span(text(),'IN +91')"));
	    	option.click();

	    	driver.findElement(By.xpath("//span/input[@type='submit']")).click();
	    	driver.findElement(By.id("continue")).click();
	    	Thread.sleep(10000);
	    }
	   /* @Test(priority = 2)
	    public void searchAndAddToCart() {
	        // Search for a product
	        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	        searchBox.sendKeys("laptop");
	        searchBox.submit();

	        // Click on first result
	        WebElement firstProduct = driver.findElement(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a"));
	        firstProduct.click();

	        // Switch to new tab if opened
	        for (String handle : driver.getWindowHandles()) {
	            driver.switchTo().window(handle);
	        }

	        // Add to cart
	        WebElement addToCartButton = driver.findElement(By.id("add-to-cart-button"));
	        addToCartButton.click();

	        // Validate added to cart message
	        WebElement confirmation = driver.findElement(By.cssSelector("#sw-gtc > span > a"));
	        Assert.assertTrue(confirmation.isDisplayed(), "Add to cart confirmation not visible!");
	    }

	    @Test(priority = 3)
	    public void logout() throws InterruptedException {
	        // Hover over account menu
	        WebElement accountList = driver.findElement(By.id("nav-link-accountList"));
	        actions.moveToElement(accountList).perform();
	        Thread.sleep(2000);

	        // Click sign out
	        WebElement signOut = driver.findElement(By.xpath("//span[text()='Sign Out']"));
	        signOut.click();

	        // Validate user is logged out
	        Assert.assertTrue(driver.findElement(By.id("ap_email")).isDisplayed(), "Logout failed!");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }*/
	}


