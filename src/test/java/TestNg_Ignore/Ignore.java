package TestNg_Ignore;

import org.testng.annotations.Test;

@org.testng.annotations.Ignore
public class Ignore {

	
	@Test
	public void test1()
	{
		System.out.println("this is test1");
	}
	@Test
	public void test2()

	{
		System.out.println("this is test2");
	}
}
