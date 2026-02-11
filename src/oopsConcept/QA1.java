package oopsConcept;

public class QA1 
{
    public QA1()
    {
    	System.out.println("This is Constructor of QA1");
    }
	public void sum(int a, int b)
	{
		int c = a+b;
	    System.out.println("sum of a&b: " + c);
    }

	
	public static void main(String[] args)
	{
		QA1 q1 = new QA1();
		q1.sum(20, 30);
	}
	
}
