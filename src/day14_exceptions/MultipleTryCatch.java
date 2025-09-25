package day14_exceptions;

import java.util.Scanner;

public class MultipleTryCatch {

	public static void main(String[] args) {
		// arithmetic exception
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num= sc.nextInt();
		
		try
		{
			double result = 124/num;
		}
		catch(ArithmeticException a )
		{
			System.out.println("Arithmetic exception thrown...");
		}
		catch(NumberFormatException b)
		{
			System.out.println("Number format exception thrown...");
		}
		catch(NullPointerException c)
		{
			System.out.println("Null pointer exception thrown...");
		}
		catch(ArrayIndexOutOfBoundsException d)
		{
			System.out.println("Array index exception thrown...");
		}
		
		System.out.println("The execution completed");

	}

}
