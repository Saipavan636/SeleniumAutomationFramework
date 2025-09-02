package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class Googlesearchpageobjects {
	
	WebDriver driver=null;
	
	By textbox_search=By.id("APjFqb");
	By button_search=By.name("btnK");
	
 public Googlesearchpageobjects(WebDriver driver)
 {
	 this.driver=driver;
 }
public void setTextinsearchbox(String text)
{
	driver.findElement(textbox_search).sendKeys(text);
}
public void clickonsearch()
{
	driver.findElement(button_search).sendKeys(Keys.RETURN);
}

}
