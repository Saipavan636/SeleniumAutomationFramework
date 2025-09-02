package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import config.Propertiesfile;



public class TestNg_demo {
	
	private static WebDriver driver =null;
	public static String browsername=null;

	@BeforeTest
	public void setuptest()
	{
		Propertiesfile.getproperties();
		
		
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
		
		
		driver.get("https://www.google.com/");
		
			
	}
	@AfterTest
	public void Exittest()
	{
		driver.close();
		System.out.println("test executed successfully");
		
	}

}
