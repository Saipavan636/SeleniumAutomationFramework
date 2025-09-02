package TestNg_Retryfailed;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Retryfailed {

	@Test
	public void test1()
	{
		System.out.println("this is test1");
	}
	
	@Test
	public void test2()
	{
		System.out.println("this is test2");
		//int i=1/0;
	}
	
	@Test(retryAnalyzer = TestNg_Retryfailed.RetryAnalyser.class)
	public void test3()
	{
		System.out.println("this is test3");
		Assert.assertTrue(0>1);
	
	}
	
}
