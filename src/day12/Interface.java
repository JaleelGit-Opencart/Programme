package day12;

interface Shape                             // creating interface
{
	int a=10,b=20;                               // final and static variables by default
	
	void Circle();                         // interface supports abstract method
	
	static void Rectangle()                 // supports static methods. also it is public by default (if we dont specify static, error.)
	{
		System.out.println("This is static method");
	}
 
	default void Parabola()                 // supports default methods (if we dont specify default, error.)
	{
		System.out.println("This is default method");
	}

	
}

// creating a class to implement abstract methods of interface

class ImplementClass implements Shape
{
   public void Circle()                      // making the method public equalent to that of in interface.
   {
	   System.out.println("This is circle");
	  
   }

}


public class Interface {

	public static void main(String[] args) {
		
		ImplementClass obj = new ImplementClass();    // creating object for a class.
		
// accessing the stuff with class object
		System.out.println("Contents through class object");
		System.out.println();
		System.out.println(obj.a);
		obj.Circle();
		Shape.Rectangle();                 // static method can directly be accessed
		obj.Parabola();
		System.out.println();

// accessing contents through object reference of interface
		
	//	Shape obj2=new Shape();         // gives error
		Shape obj2= new ImplementClass();
		System.out.println(obj2.a);
		obj2.Circle();
		Shape.Rectangle();
		obj2.Parabola();
	}

}
