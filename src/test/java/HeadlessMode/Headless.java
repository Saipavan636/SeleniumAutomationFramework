package HeadlessMode;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Headless {

	public static void main(String[] args) {
		test();
	}
	
	public static void test() {
		
		
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--headless");
	options.addArguments("--window-size=1920,1080");
	
	WebDriver driver=new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demoqa.com/?utm_source=chatgpt.com");
	
	System.out.println(driver.getTitle());

	//driver.findElement(By.className("card-up")).clear();
	
	System.out.println("completed");
	
	driver.close();
	
	}
	
}
