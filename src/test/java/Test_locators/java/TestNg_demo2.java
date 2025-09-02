package Test_locators.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Pages.Googlesearchpageobjects;

public class TestNg_demo2 {
	
	private static WebDriver driver =null;

	@BeforeTest
	public void setuptest()
	{
		driver=new ChromeDriver();
		Googlesearchpageobjects searchobj=new Googlesearchpageobjects(driver);
		driver.get("https://www.google.com/");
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
