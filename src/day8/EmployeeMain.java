package day8;

public class EmployeeMain {

	public static void main(String[] args) {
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
			
	}

}
