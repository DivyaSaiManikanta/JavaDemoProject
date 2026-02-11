package oopsAbstraction;

public class CallDemoAbsClass extends DemoAbsClass

{
     public void meth2() {
    	 System.out.println("this is my paassword");
     }
     
     public static void main (String[] args )
     {
    	 CallDemoAbsClass cdc = new CallDemoAbsClass();
    	 cdc.meth1();
    	 cdc.meth2();
     }
}

//Abstraction is used to hide implementation details and show only the required functionality.
//
//First, we create an abstract class and declare abstract methods without a body.
//Abstract methods define WHAT needs to be done, not HOW it is done.
//
//When a class contains at least one abstract method, the class must be declared as abstract.
//
//The purpose of an abstract class is to provide a common blueprint for other classes.
//It ensures that all child classes follow a fixed structure.
//
//Next, we create another class that extends this abstract class.
//The child class provides the actual implementation of the abstract methods.
//
//In this way, the logic (such as password handling) is hidden from the main class.
//The main method interacts only with the abstract reference, not the implementation.
//
//This approach achieves abstraction by hiding internal details
//and exposing only essential behavior to the user.