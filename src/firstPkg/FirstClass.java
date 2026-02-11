package firstPkg;

public class FirstClass
{
  int a = 10;
  float b = 10.5f;
  
  char c = 'X';
  boolean d = false;
  
  String e = "Java";
  
  public void method()
  {
	  System.out.println(a);
	  
	  System.out.println(b);
	  
	  System.out.println(c);
	  
	  System.out.println(d);
	  
	  System.out.println(e);	  	  	 
  }
  
  
  public static void main(String[] args) 
	
  {
	  FirstClass fc = new FirstClass();
	  fc.method();
	  
	}
	  

    
}
