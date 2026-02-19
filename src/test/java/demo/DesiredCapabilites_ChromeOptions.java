package demo;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class DesiredCapabilites_ChromeOptions {
	
	@Test
	public void localCapabilites_modernOptions_demo() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized");
		options.setAcceptInsecureCerts(true);
		
		// 
		options.addArguments("--incognito"); 
		options.addArguments("--disable-notifications"); 
		options.addArguments("--disable-extensions");
		
		WebDriver driver = new ChromeDriver(options);
		try {
			driver.get("https://the-internet.herokuapp.com/");
			
			Capabilities caps = ((HasCapabilities) driver).getCapabilities();
			System.out.println("Broswer : "+caps.getBrowserName());
			System.out.println("Browser Version : "+caps.getBrowserVersion());
			System.out.println("Platform : "+caps.getPlatformName());
			
			//
			System.out.println("Accept Insecure Certs? " + caps.getCapability("acceptInsecureCerts"));
			System.out.println("Chrome Options: " + caps.getCapability("goog:chromeOptions"));
			//Capabilities caps = ((HasCapabilities) driver).getCapabilities(); 
			for (String key : caps.asMap().keySet()) { 
				System.out.println(key + " : " + caps.getCapability(key)); 
			}
		}
		finally {
			driver.quit();
		}
		
	}

}
