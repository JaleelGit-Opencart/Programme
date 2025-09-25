package day9;

public class Shirts {

	int size;
	double rate;
	String brand;
	
	// default constructor (without params)
	
	Shirts()
	{
		size=36;
		rate=654;
		brand="VDG";
	}
	
	// constructor with two params
	
	Shirts(int s, int r)
	{
		size=s;
		rate=r;
	}
	
	// constructor with three params
	
	Shirts(int s, int r, String b)
	{
		size=s;
		rate=r;
		brand =b;
	}
	
	// constructor with same num params but dif data types
	
	Shirts(int s, double r, String b)
	{
		size=s;
		rate= r;
		brand =b;
	}
	
	// constructor with same num params same data types but dif order
	
	Shirts(int s, String b, double r)
	{
		size=s;
		rate= r;
		brand =b;
		
	}
	
	// method to display
	
	void display()
	{
		System.out.println(size+"  "+rate+"  "+brand);
		
	}
}
