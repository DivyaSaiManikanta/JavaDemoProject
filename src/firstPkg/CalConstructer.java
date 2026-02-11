package firstPkg;

public class CalConstructer 

{

	// Instance variables
    int a;
    int b;

    // PARAMETERIZED CONSTRUCTOR
    public CalConstructer (int a, int b) {
        this.a = a;
        this.b = b;

        int c = a + b;
        System.out.println("Addition using constructor: " + c);
    }

    // NON-VOID METHOD WITH PARAMETERS
    public int sum(int a, int b) {
        int c = a + b;
        System.out.println("Sum of a & b: " + c);
        return c;
    }

    // NON-VOID METHOD WITHOUT PARAMETERS
    public int addition() {
        int a = 20;
        int b = 30;
        int c = a + b;
        System.out.println("Addition without parameters: " + c);
        return c;
    }

    // VOID METHOD WITHOUT PARAMETERS
    public void subtraction() {
        int a = 40;
        int b = 20;
        int c = a - b;
        System.out.println("Subtraction result: " + c);
    }

    // MAIN METHOD (Execution starts here)
    public static void main(String[] args) {

    	 // Object creation → constructor gets called
        //  Intiliazes the variables (40, 50)
         CalConstructer cal = new CalConstructer(40, 50);

        // Calling method with parameters
        cal.sum(30, 40);

        // Calling method without parameters
        int x = cal.addition();
        System.out.println("Returned value from addition(): " + x);

        // Calling void method
        cal.subtraction();
    }
}	
	
	
	
	

