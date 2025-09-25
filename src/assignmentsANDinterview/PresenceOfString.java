package assignmentsANDinterview;

import java.util.Scanner;

public class PresenceOfString {

	public static void main(String[] args) {
	   Scanner sc= new Scanner(System.in);
		String[]s1 = {"hyderabad","bengaluru","chennai","mumbai","delhi"};
		System.out.println("Enter your string");
		String s2=sc.next();
		int n= s1.length;
		for(int i=0 ; i<n ; i++) 
		{
			if(s1[i].equals(s2))
			{
				
				
			}
			System.out.println("Your string is present in the array");
		}
		//System.out.println("Array doesnt contain your string");
		

	}

}