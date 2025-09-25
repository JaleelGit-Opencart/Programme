package day8;

public class Employee {
	
// creating variables of the class (out of main method)
	
	int id;
	String name;
	String job;
	int salary;
	
// creating the methods (out of main method)
	
	void display()
	{
		System.out.println("id -- "+id);
		System.out.println("name -- "+name);
		System.out.println("job -- "+job);
		System.out.println("salary -- "+salary);
	}
	

/*	public static void main(String[] args) {
		
// creating objects (inside main method)
		
		Employee emp1=new Employee();
		Employee emp2=new Employee();
		
// Assigning the values to the object
		
		emp1.id=101;
		emp1.name="Jack";
		emp1.job="Contractor";
		emp1.salary=50000;
		
		emp1.display();
		System.out.println();

		emp2.id=102;
		emp2.name="Paul";
		emp2.job="Manager";
		emp2.salary=65000;
		
		emp2.display();
	}                                                       */

}
