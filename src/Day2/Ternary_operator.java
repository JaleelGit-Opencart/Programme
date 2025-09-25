package Day2;

import java.util.Scanner;

public class Ternary_operator {

	public static void main(String[] args) {

//example 1 
		/*
		int a=1000, b=200;
		boolean b1= true,b2=false;
		
		boolean s = (a>b) ? b1 : b2;
		System.out.println(s);
		*/
		
//example 2
		Scanner sc=new Scanner(System.in);
		int age;
		System.out.println("enter the age");
		age = sc.nextInt();
		String t =(age>18) ? "ELIGIBLE FOR VOTE":"NOT ELIGIBLE FOR VOTE";
		System.out.println(t);
	}

}
