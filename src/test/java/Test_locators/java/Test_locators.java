package Test_locators.java;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.Googlesearch;

public class Test_locators {
	
	private static WebDriver driver=null;
	public static void main(String[] args) throws InterruptedException {
		
		googlesearch();
		
	}
	public static void googlesearch() throws InterruptedException
	{
		driver=new ChromeDriver();

		driver.get("https://www.google.com/");
		
		Googlesearch.textbox_search(driver).sendKeys("selenium");
		
		Googlesearch.button(driver).sendKeys(Keys.RETURN);
		
		//driver.close();
	}

	}


