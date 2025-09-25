package day14_exceptions;

import java.util.Scanner;

public class Exception_Class {

	public static void main(String[] args) {
// arithmetic exception
	/*	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number");
		int num= sc.nextInt();
		
		try
		{
			double result = 124/num;
		}
		catch(Exception ex)
		{
			System.out.println("YOU ENCOUNTERED EXCEPTION");
		}
		System.out.println("Execution completed");          
		
// Number format Exception - converting string to int
		
         String s="hsjdj";	
		try
		{
			Integer.parseInt(s);
		}
		catch(Exception ex)
		{
			System.out.println("YOU ENCOUNTERED EXCEPTION");
		}
		System.out.println("Execution completed");            
		
// null pointer exception - finding the length of null string
	
         String str="hkjdh";
		try
		{
			System.out.println(str.length());
		}
		catch(Exception ex)
		{
			System.out.println("YOU ENCOUNTERED EXCEPTION");
		}
		System.out.println("Execution completed");             */
		
// array index exception - inserting element into array
		
		Scanner scf=new Scanner(System.in);
		int a[]= new int[4];
		System.out.println("Enter your number to insert");
		int numb =scf.nextInt();
		System.out.println("enter the position in array");
		int  pos=scf.nextInt();
		
	
		try
		{
			a[pos]=numb;
		}
		catch(Exception ex)
		{
			System.out.println("YOU ENCOUNTERED EXCEPTION");
		}
		System.out.println("Execution completed");         
		
		
		
		
		
		

	}

}
