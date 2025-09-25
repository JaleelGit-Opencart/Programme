package Day1;

import java.util.Scanner;

public class Scanner_class {
	public static void main (String[] args)
			{
		
		Scanner sc = new Scanner(System.in);
		  System.out.println("Enter Integer value");
		  int a= sc.nextInt();
		  System.out.println(a*2.5);
		  System.out.println("enter the decimal value");
		 double b= sc.nextDouble();
		 System.out.println(b*3.5);
		 System.out.println("enter string");
		 String c=sc.next();
		 System.out.println("you have entered - "+c);
		 
		  
			}
	
	
	

}
