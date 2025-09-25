package day9;

public class MethodOverloading {
	
//variables
	
	int a,b,c;
	double d;
	
// Type 1 : no params
	
	void sum()
	{
		a=25;
		b=30;
		System.out.println("The sum is - "+(a+b));
	}
	
// Type 2 : with params
	
	void sum(int x, int y)
	{
		a=x;
		b=y;
		System.out.println("The sum is - "+(a+b));
	}

// Type 3 : with params of different data types
	
	void sum(int x, double y)
	{
		a=x;
		d=y;
		System.out.println("The sum is - "+(a+d));	
	}
	
// Type 4 : with unequal num of params
	
	void sum(int x, double y, int z)
	{
		a=x;
		d=y;
		b=z;
		System.out.println("The sum is - "+(a+b+d));
	}
	
// Type 5 : with unequal sequence of params
	void sum(int x, int z, double y)
	{
		a=x;
		d=y;
		b=z;
		System.out.println("The sum is - "+(a+b+d));
	}
	
public static void main(String[] args) {
	
// Creating object
	
	MethodOverloading add= new MethodOverloading();
	
// accessing sum method with different data sets
	add.sum();                  // Type 1
	add.sum(23, 25.32);         // Type 2
	add.sum(12, 78);            // Type 3
	add.sum(89, 12.45, 7);      // Type 4
	add.sum(56, 85, 21.56);     // Type 5

	}

}
