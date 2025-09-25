package day9;

public class ConstructorOverloading {
// variables
	int a,b,c;
	double d;
	
	// Type 1 : without params
	
	ConstructorOverloading()
	{
		a=25; b=40;c=69;
	}
	
	// Type 2 : with params
	
	ConstructorOverloading(int x, int y)
	{
		a=x;
		b=y;
	}
	
	// Type 3 : 
	ConstructorOverloading(int x, double y)
	{
		a=x; d=y;
	}
	
	// Type 4 :
	ConstructorOverloading(double y, int x)
	{
		d=y; b=x;
	}
	
	void display()
	{
		System.out.println(a+" "+b);
	}
	public static void main(String[] args) {
	
		ConstructorOverloading sum= new ConstructorOverloading(20.5, 25);
		sum.display();
	}

}
