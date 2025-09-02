package Waiting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Waitmethods {

	public static void main(String[] args) {


		WebDriver driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://www.google.com/?zx=1756363511576&no_sw_cr=1");

		driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");


		WebElement searchbutton= driver.findElement(By.className("gNO89b"));


		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


		WebElement element=wait.until(ExpectedConditions.elementToBeClickable(searchbutton));
		
		searchbutton.sendKeys(Keys.RETURN);


		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.close();

	}

}
