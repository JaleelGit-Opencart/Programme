package day14_exceptions;

import java.util.Scanner;

public class Exception_Handling {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]= new int[4];
		System.out.println("Enter your number to insert");
		int num =sc.nextInt();
		System.out.println("enter the position in array between 0 to 3");
		int  pos=sc.nextInt();
		 
		// exception handling
		try
		{
			a[pos]=num;                        // statement of exception
		}
		catch(ArrayIndexOutOfBoundsException k)
		{
			System.out.println(k.getMessage());
			System.out.println(k.fillInStackTrace()); 
			System.out.println("You have entered invalid position");
		}            
		
		 
		System.out.println("The execution ended");

	}

}
