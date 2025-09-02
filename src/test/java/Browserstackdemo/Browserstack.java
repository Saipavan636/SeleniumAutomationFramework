package Browserstackdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class Browserstack {
    public static final String USERNAME = "your_browserstack_username";
    public static final String ACCESS_KEY = "your_browserstack_access_key";

    public static final String URL = "https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    public static void main(String[] args) {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            // Set capabilities for the browser/device you want
            caps.setCapability("browserName", "Chrome");
            caps.setCapability("browserVersion", "latest");
            caps.setCapability("os", "Windows");
            caps.setCapability("osVersion", "10");
            caps.setCapability("name", "BrowserStack Demo Test"); // test name
            caps.setCapability("build", "Build-1"); // optional build name

            // Create remote WebDriver session
            WebDriver driver = new RemoteWebDriver(new URL(URL), caps);

            // Test steps
            driver.get("https://www.saucedemo.com/");
            WebElement username = driver.findElement(By.id("user-name"));
            WebElement password = driver.findElement(By.id("password"));
            WebElement loginButton = driver.findElement(By.id("login-button"));

            username.sendKeys("standard_user");
            password.sendKeys("secret_sauce");
            loginButton.click();

            // Output the page title
            System.out.println("Page title after login: " + driver.getTitle());

            // Close browser session
            driver.quit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
