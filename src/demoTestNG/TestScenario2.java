package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario2 
{
    @Test
	public void first_testcase()
	{
		System.out.println("first_testcase");
		Assert.assertEquals("Hello", "Hello");
	}
    @Test
	public void second_testcase()
	{
		System.out.println("second_testcase");
		Assert.assertEquals("Hello", "Hello");
	}
    @Test
	public void third_testcase()
	{
		System.out.println("third_testcase");
		Assert.assertEquals("Hello", "Hello");
	}
    @Test
	public void fourth_testcase()
	{
		System.out.println("fourth_testcase");
		Assert.assertEquals("Hello", "Hello");
	}@Test
	public void firth_testcase()
	{
		System.out.println("fifth_testcase");
		Assert.assertEquals("Hello", "Hello");
	}@Test
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
		Assert.assertEquals("Hello", "Hello");
	}
}
