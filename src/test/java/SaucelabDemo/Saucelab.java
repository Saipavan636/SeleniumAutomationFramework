package SaucelabDemo;



	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import org.openqa.selenium.remote.DesiredCapabilities;

	import java.net.URL;

	public class Saucelab {
	    public static final String SAUCE_USERNAME = "your-username";
	    public static final String SAUCE_ACCESS_KEY = "your-access-key";

	    public static void main(String[] args) {
	        try {
	            DesiredCapabilities caps = new DesiredCapabilities();
	            caps.setCapability("platformName", "Windows 10");
	            caps.setCapability("browserName", "chrome");
	            caps.setCapability("browserVersion", "latest");

	            // Sauce Labs remote URL
	            String sauceUrl = "https://" + SAUCE_USERNAME + ":" + SAUCE_ACCESS_KEY + "@ondemand.saucelabs.com:443/wd/hub";

	            WebDriver driver = new RemoteWebDriver(new URL(sauceUrl), caps);

	            // Test steps
	            driver.get("https://www.saucedemo.com/");
	            WebElement username = driver.findElement(By.id("user-name"));
	            WebElement password = driver.findElement(By.id("password"));
	            WebElement loginButton = driver.findElement(By.id("login-button"));

	            username.sendKeys("standard_user");
	            password.sendKeys("secret_sauce");
	            loginButton.click();

	            // Print page title after login
	            System.out.println("Page Title After Login: " + driver.getTitle());

	            // End session
	            driver.quit();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


