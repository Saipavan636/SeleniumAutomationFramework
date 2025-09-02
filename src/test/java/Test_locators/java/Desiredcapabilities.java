package Test_locators.java;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import Pages.Googlesearch;

public class Desiredcapabilities {


	public static void main(String[] args) {
	
		   
		DesiredCapabilities capabilities = new DesiredCapabilities();

		capabilities.setCapability(ChromeOptions.CAPABILITY, true);

		WebDriver driver = new FirefoxDriver();

		DesiredCapabilities caps=new DesiredCapabilities();

		caps.setCapability("ignoreProtectedModeSettings",true);

//		WebDriver driver=new ChromeDriver();

		driver.get("https://www.google.com/");

		Googlesearch.textbox_search(driver).sendKeys("selenium");

		Googlesearch.button(driver).sendKeys(Keys.RETURN);
		
//		driver.close();

	}

}
