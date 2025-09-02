package TestNg_Dependencies;

import org.testng.annotations.Test;

public class Dependencies {

	@Test(dependsOnMethods = {"test2"}, priority=1)
	public void test1()
	{
		System.out.println("this is test1");
	}
	
	
	@Test(dependsOnGroups = "sanity.*")
	public void test2()
	{
		System.out.println("this is test2");
	}
	
	@Test(dependsOnGroups = "sanity1")
	public void test3()
	{
		System.out.println("this is test3");
	}
	
	
	@Test(groups = "sanity1")
	public void test4()
	{
		System.out.println("this is test4");
	}
}

