package oopsEncapsulation;

public class PersonDemo {
	      

	    public static void main(String[] args) {

	        Person person = new Person();

	        // These methods will work AFTER you add them in Person class
	        person.setName("Virat");
	        person.setAge(18);

	        System.out.println("Name: " + person.getName());
	        System.out.println("Age: " + person.getAge());
	    }
	}

