package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario_Assertions 
{
	@Test
	public void first_testcase()
	{
		System.out.println("first_testcase");
		
		Assert.assertEquals("Hello", "Hello World"); //failed - Hard Assertion
		
		System.out.println("Step1 exectued Successfully1");
	}
    @Test
	public void second_testcase()
	{
		System.out.println("second_testcase");
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("Hello", "Hello World"); // failed - Soft Assertion
		System.out.println("Step1 exectued Successfully1");
		sa.assertAll();
		
		//sa.assertAll() is used with Soft Assertions to report all collected failures at the end of the test.
		//Without it, your test will pass even if assertions fail — which is dangerous.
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

//There are two types of assertions commonly used in QA automation:
//
//1) Hard Assertion
//- Stops execution immediately when it fails
//- Used when the test must stop
//
//2) Soft Assertion
//- Continues execution even if an assertion fails
//- Collects all failures
//- Needs assertAll() to actually fail the test
//
//assertAll() tells TestNG:
//"Now raise all the failures you collected so far."





