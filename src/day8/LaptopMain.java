package day8;



public class LaptopMain {

	public static void main(String[] args) {
		// creating object
				Laptop obj=new Laptop("LENOVO", 45000, 6);   // automatically invokes constructor
				obj.display();
				System.out.println();
				
				// set data using variables
				obj.brand="DELL";
				obj.cost=68000;
				obj.cores=8;
				obj.display();              // calling display method
				System.out.println();
				
				// set data using method
				obj.setData("SAMSUNG", 63000, 7);
				obj.display();  // calling diaplay method

	}

}
