package Day4;

import java.util.Scanner;

public class LargestOfTwoNums {
	public static void main (String[] args)
	{
		int a,b;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value of a");
		a =sc.nextInt();
	    System.out.println("enter the value of b");
        b=sc.nextInt();
        if(a>b)
        {
        	System.out.println("a is largest");
        }
        else
        {
        	System.out.println("b is largest");
        }
	}

}
