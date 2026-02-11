package oopsPolymorphism;
//Compile Time Polymorphism decision was made at COMPILE TIME
public class Calculator {

	    // Method with 2 parameters
	    int add(int a, int b) {
	        return a + b;
	    }

	    // Method with 3 parameters
	    int add(int a, int b, int c) {
	        return a + b + c;
	    }

	    // Method with different data type
	    double add(double a, double b) {
	        return a + b;
	    }

	    public static void main(String[] args) {

	        Calculator calc = new Calculator();

	        System.out.println(calc.add(10, 20));        // Calls add(int, int)
	        System.out.println(calc.add(10, 20, 30));    // Calls add(int, int, int)
	        System.out.println(calc.add(5.5, 4.5));      // Calls add(double, double)
	    }
	}

