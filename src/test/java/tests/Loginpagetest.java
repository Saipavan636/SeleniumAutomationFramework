package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Basetest;
import pages.LoginPage;

public class Loginpagetest extends Basetest{     //--inheritance
	
	@Test
	public void testValidLogin()

	{
		LoginPage login=new LoginPage(driver);
		
		login.enterusername("admin@yourstore.com");
		login.enterpassword("admin");
		login.clickonlogin();
		
		System.out.println("title is : "+driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "Dashboard / nopCommerce administration");
			
		
	}
}
