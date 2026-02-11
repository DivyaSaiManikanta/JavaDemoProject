package oopsConcept;

public class QA4 extends QA2
{

	public void div(int a, int b)
	{
		int c = a/b;
	    System.out.println("div of a&b: " + c);
    }

	
	public static void main(String[] args)
	{
		QA4 q4 = new QA4();
		q4.div(40,20);
		q4.sub(30,20);
		q4.sum(10, 20);
	}
	
}
