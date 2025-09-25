package programs;

import java.util.Scanner;

public class Day1_FactorialOfNumber {

	public static void main(String[] args) {
	/*	Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num =sc. nextInt();
		int fact=1,i;
		
		for (i=num ;i>=1 ;i--)    //5      4      
		{                         
			fact=fact*i;         // 5*1    5*4
		}
           System.out.println("Factorial of given number is - "+fact);
	}  */

//Using while loop:
Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		int num =sc.nextInt();
		int fact=1;
		int i=num;
		while(i>=1)
		{
			fact=fact*i;
					i-=1;
		}
		System.out.println("Factorial of given number is - "+fact);


	}

}
