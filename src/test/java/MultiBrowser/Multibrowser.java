package MultiBrowser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Multibrowser {
	static WebDriver driver=null;
	
	
	@org.testng.annotations.Parameters("browsername")
	@BeforeTest
	public void setuptest(String browsername)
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
		
		
		driver.get("https://www.google.com/");
		
			
	}
	@AfterTest
	public void Exittest()
	{
		driver.close();
		System.out.println("test executed successfully");
		
	}
}
