package demoTestNG;

import org.testng.annotations.Test;

public class TestScenario4 
{
    @Test
	public void first_testcase()
	{
		System.out.println("first_testcase");
	}
    @Test(groups = "Regression")
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
    @Test
	public void third_testcase()
	{
		System.out.println("third_testcase");
	}
    @Test
	public void fourth_testcase()
	{
		System.out.println("fourth_testcase");
	}@Test
	public void firth_testcase()
	{
		System.out.println("fifth_testcase");
	}@Test
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
}
