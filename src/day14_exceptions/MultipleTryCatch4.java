package day14_exceptions;

import java.util.Scanner;

public class MultipleTryCatch4 {

	public static void main(String[] args) {
		// array index exception - inserting element into array
		
		Scanner sc=new Scanner(System.in);
		int a[]= new int[4];
		System.out.println("Enter your number to insert");
		int num =sc.nextInt();
		System.out.println("enter the position in array");
		int  pos=sc.nextInt();
		
	
		try
		{
			a[pos]=num;
		}
		catch(ArithmeticException ac )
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
