package Test_locators.java;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extentreportsdemo {

	static WebDriver driver=null;
	public static void main(String[] args) {
		
		ExtentReports extent = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter("Extentreport.html");
        extent.attachReporter(spark);
         
        ExtentTest test1=extent.createTest("Google search");
        driver=new ChromeDriver();
        
        test1.log(Status.INFO, "starting testcase");
        driver.get("https://www.google.com/");
        test1.pass("navigated to google.com");
        //searchbox
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
        test1.pass("entered text in searchbox");
        
        driver.findElement(By.name("btnK")).sendKeys(Keys.RETURN);
        test1.pass("clicked on search");
        
        driver.close();
        test1.pass("closed the browser");
        
        
        //failed report
        ExtentTest test2=extent.createTest("Google search test2");
        driver=new ChromeDriver();
        
        test2.log(Status.INFO, "starting testcase");
        driver.get("https://www.google.com/");
        test2.pass("navigated to google.com");
        //searchbox
        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
        test2.pass("entered text in searchbox");
        
        driver.findElement(By.name("btnK")).sendKeys(Keys.RETURN);
        test2.fail("clicked on search");
        
        driver.close();
        test2.pass("closed the browser");
        
        extent.flush();
	}

}
