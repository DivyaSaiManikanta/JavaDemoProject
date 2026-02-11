package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenarioDependencies 
{
	@Test
	public void Registration()
	{
		System.out.println("open Registration");
		Assert.assertEquals(true, true);
	}
    @Test(dependsOnMethods = "Registration")
	public void Login()
	{
		System.out.println("Open Login");
	}
    @Test(dependsOnMethods = "Login")
	public void Homepage()
	{
		System.out.println("Open Homepage");
	}
	
}
