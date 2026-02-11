package oopsEncapsulation;

public class Person {
	
	    // Private variables (Encapsulation starts here)
	    private String name;
	    private int age;

	    public static void main(String[] args) {

	        Person person = new Person();

	        // Allowed: access within the same class
	        person.name = "Rohit";
	        person.age = 45;

	        System.out.println("Name: " + person.name);
	        System.out.println("Age: " + person.age);
	    }

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}
	}

