package oopsConcept;

public class QA2 extends QA1
{

	public void sub(int a, int b)
	{
		int c = a-b;
	    System.out.println("sub of a&b: " + c);
    }

	
	public static void main(String[] args)
	{
		QA2 q2 = new QA2();
		q2.sub(20, 30);
		q2.sum(10, 20);
	}
	
}
