package Test_locators.java;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.Googlesearchpageobjects;

public class Googlesearchpagetest {
	
	private static WebDriver driver =null;

	public static void main(String[] args) {
		
		googlesearch();
	}
	
	public static void googlesearch()
	{
		driver=new ChromeDriver();

		
		Googlesearchpageobjects searchobj=new Googlesearchpageobjects(driver);
		driver.get("https://www.google.com/");
		searchobj.setTextinsearchbox("selenium");
		searchobj.clickonsearch();
		
		
	}

}
