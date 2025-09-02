package AutoIt;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autoitdemo {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		test();
	}

	
	public static void test() throws IOException, InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.dev2qa.com/demo/upload/uploadFileTest.html?utm_source=chatgpt.com");
		
		WebElement element=driver.findElement(By.xpath("//input[@name='uploadFileInputBox']"));
		
		element.click();
		
		Runtime.getRuntime().exec("C:\\Users\\saipavan.emmadi\\Downloads\\Fileupload.exe");
		
		Thread.sleep(2000); 
		
		System.out.println("completed");
		
		driver.close();
	}
}
