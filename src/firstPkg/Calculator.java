package firstPkg;

public class Calculator 



{
//Non-void method (returns int)
public int addition() 
{
    int a = 10;
    int b = 20;
    return a + b;
}

// Void method
public void subtraction() 
{
    int a = 30;
    int b = 10;
    System.out.println("Subtraction: " + (a - b));
}

// Method with parameters
public void sum(int a, int b) 
{
    int c = a + b;
    System.out.println("Sum: " + c);
}

public static void main(String[] args) {

    Calculator cal = new Calculator();

    int x = cal.addition();   // valid
    System.out.println("Addition result: " + x);

    cal.subtraction();        
    cal.sum(20, 30);
    cal.sum(50, 60);
    cal.sum(70, 80);
}
}