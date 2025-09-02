package Waiting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class Fluentwait {
	
	public static void main(String[] args) {
		test();
	}

	
	public static void test() 
	{

		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/?utm_source=chatgpt.com");
		
		

		driver.findElement(By.className("card-up")).click();
		

        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
            .withTimeout(Duration.ofSeconds(20))
            .pollingEvery(Duration.ofMillis(500))
            .ignoring(NoSuchElementException.class);

        WebElement element = fluentWait.until(d -> d.findElement(By.className("text")));
        
        if(element.isEnabled())
        {
        	System.out.println("element found");
        }
        
        element.click();
		
	}
}


