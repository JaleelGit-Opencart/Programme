package day10;

public class StaticKeyWord {
// creating static variable.
	int a=5;
	static int b=10;  //static
	String c;
	
// creating static method
	static void stat()
	{
		System.out.println("This is static method");
	}
	
// creating non static method 
// Point 3 : non-static methods can use anything directly
	
	void nonstat()
	{
		System.out.println("This is non static method");
		System.out.println(a);         // accessing non static variable
		System.out.println(b);         // accessing static variable
		stat();                       // accessing static method
	}
	
	
	
	/*
	
	public static void main(String[] args) {
// Point 1 : static methods can use static stuff directly without object
		
		System.out.println(b);
		stat();  // calling without object

// Point 2 : static methods can use non-static stuff using object only.
		
		StaticKeyWord skw= new StaticKeyWord();
		System.out.println(skw.b);
		System.out.println(skw.b+" "+skw.a);
		skw.nonstat();
		

		
	}                           */

}
