package TestPriority;

import org.testng.annotations.Test;

public class Demo {

	@Test(priority = 3)
	public void test1()
	{
		System.out.println("I am in test1");
	}
	@Test(priority = 1)
	public void test2()
	{
		System.out.println("I am in test2");
	}
	@Test(priority = 0)
	public void test3()
	{
		System.out.println("I am in test3");
	}
}
