package Test_locators.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.Googlesearchpageobjects;

public class TestNg_demo {
	
	private static WebDriver driver =null;
	public static String browsername=null;

	@BeforeTest
	public void setuptest()
	{
		if(browsername.equalsIgnoreCase("chrome"))
		{
		driver=new ChromeDriver();
		}
		else if(browsername.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
	}
	
	@Test
	public static void googlesearch()
	{
		
		Googlesearchpageobjects searchobj=new Googlesearchpageobjects(driver);
		driver.get("https://www.google.com/");
		searchobj.setTextinsearchbox("selenium");
		searchobj.clickonsearch();
			
	}
	@AfterTest
	public void Exittest()
	{
		driver.close();
		System.out.println("test executed successfully");
	}

}
