package assignmentsANDinterview;

public class SwapNumbers {
	public static void main (String[] args)
	{
//Method 1 : using extra third variable		
		
		/*
		int a= 10, b=20;
		int c;
		System.out.println("before swap value of A is" + a + " and value of B is " + b);
		c=a;
		a=b;
		b=c;
		System.out.println("after swap value of A is " + a +" and value of B is " + b);
		*/
		
//Method 2 : using + and - (without using third variable)
		
		/*
		int a=10, b=20;
		System.out.println("before swap value of A is " + a +" and value of B is " + b);
		a= a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swap value of A is " + a +" and value of B is " + b);
		*/
		
//Method 3 : using * and / (a and b should not be zero)
		
		/*
		int a=10,b=20;
		System.out.println("before swap value of A is " + a +" and value of B is " + b);
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("after swap value of A is " + a +" and value of B is " + b);
		*/
		
//Method 4 : using bitwise XOR operator
		
		
		
		
		
		
		
		
		
//Method 5 : single statement
		
		int a=10,b=20;
		System.out.println("before swap value of A is " + a +" and value of B is " + b);
		b=a+b-(a=b);
		System.out.println("after swap value of A is " + a +" and value of B is " + b);
		
		
		
	}

}
