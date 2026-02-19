package demo;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CookiesDemoTest {
	
	private WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
	}
	
	@AfterMethod(alwaysRun = true)
	public void teardown() {
		if(driver != null)	driver.quit();
	}
	
	@Test
	public void addAndDeleteCookies_Demo() {
		
		driver.get("https://the-internet.herokuapp.com/");
		
		Cookie myCookie = new Cookie("trainerCookie","Mohan123");
		driver.manage().addCookie(myCookie);
		Cookie fetched = driver.manage().getCookieNamed("trainerCookie");
		
		//Demonstrating different methods
		System.out.println("Cookie value: " + fetched.getValue());
		System.out.println("Cookie domain: " + fetched.getDomain());
		if (fetched.getExpiry() != null) { 
			System.out.println("Cookie expiry: " + fetched.getExpiry()); 
			} 
		else { 
			System.out.println("Cookie expiry: Session cookie (no expiry set)"); 
			}
		System.out.println("Is Secure? " + fetched.isSecure()); 
		System.out.println("Is HttpOnly? " + fetched.isHttpOnly());
		System.out.println("Cookie JSON: " + fetched.toJson());
		Cookie anotherCookie = new Cookie("trainerCookie","Mohan123");
		System.out.println("Cookies equal? " + fetched.equals(anotherCookie));

		
		
		Assert.assertNotNull(fetched,"Cookie was NOT added!");
		Assert.assertEquals(fetched.getValue(),"Mohan123","Cookie value mismatch!");
		
		System.out.println("Added cookie: "+fetched);
		
		Set<Cookie> all = driver.manage().getCookies();
		System.out.println("Total cookies now: "+all.size());
		for(Cookie c : all) {
			System.out.println("Cookie -> "+c.getName()+" = "+c.getValue());
		}
		
		driver.manage().deleteCookieNamed("trainerCookie");
		
		Cookie afterDelete = driver.manage().getCookieNamed("trainerCookie");
		Assert.assertNull(afterDelete,"Cookie was NOT deleted!");
		
		System.out.println("Deleted cookie trainerCookie");
		
		driver.manage().deleteAllCookies();
		
		Assert.assertEquals(driver.manage().getCookies().size(),0,"All cookies are deleted");
		
	}
}
