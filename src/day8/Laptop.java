package day8;

public class Laptop {
	// creatig variables
		String brand;
		int cost;
		int cores;
		
		// method to set data in runtime
		
		void setData(String company, int price, int core)
		{
			brand=company;
			cost=price;
			cores=core;
		}
		
		//constructor to set data
		
		Laptop(String company, int price, int core)
		{
			brand=company;
			cost=price;
			cores=core;
		}
		// method to display the details
		
		void display()
		{
			System.out.println("The brand name is - "+brand);
			System.out.println("The cost is - "+cost);
			System.out.println("The cores are - "+cores);
		}
}
