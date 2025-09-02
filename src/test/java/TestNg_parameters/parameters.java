package TestNg_parameters;


import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameters {

	

	@Test
	@Parameters({"Myname"})
	public void test(@Optional("pavan") String name)
	{
		System.out.println("My name is : "+name);
	}
}
