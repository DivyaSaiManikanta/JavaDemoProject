package demoTestNG;

import org.testng.annotations.Test;

public class TestScenario12 
{
    @Test(priority=1)
	public void first_testcase()
	{
		System.out.println("first_testcase");
	}
    @Test
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
    @Test(priority=2)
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
	}@Test(priority=-1)
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
}
