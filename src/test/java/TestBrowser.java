import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBrowser {

	public static void main(String[] args) {
		
		WebDriver driver=new FirefoxDriver();
		
		driver.get("https://www.google.com/");
		
		WebElement search=driver.findElement(By.id("APjFqb"));
		
		search.sendKeys("selenium");
		
		driver.close();
 
		
	}

}
	