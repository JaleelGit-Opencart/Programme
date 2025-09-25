package Day4;

import java.util.Scanner;

public class SmallestOfThree {
	public static void main (String[] args)
	{
		Scanner sc= new Scanner(System.in);
		int a,b,c;
		System.out.println("enter the value of A");
		a= sc.nextInt();
		System.out.println("enter the value of b");
		b=sc.nextInt();
		System.out.println("enter the value of c");
		c=sc.nextInt();
		if(a<b && a<c)
		{
			System.out.println("a is amallest");
		}
		else if (b<c)
		{
			System.out.println("b is smallest");
		}
		else
		{
			System.out.println("c is smallest");
		}
	}

}
