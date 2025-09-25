package assignmentsANDinterview;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		String s1 = "shgfjfghs";
		String s2 = "";
	/*	int n=s1.length();
		for (int i=n-1 ;i>=0 ;i--)
		{
			s2=s2+s1.charAt(i);
		}
         if(s1.equals(s2))
         {
        	 System.out.println("the given string is palindrome");
         }else
         {
        	 System.out.println("the given string is not palindrome");
         }    */
         
//to read string from console
         
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your string");
        String  org_str = sc.next();
        int m=org_str.length();
		for (int i=m-1 ;i>=0 ;i--)
		{
			s2=s2+org_str.charAt(i);
		}
         if(org_str.equals(s2))
         {
        	 System.out.println("the given string is palindrome");
         }else
         {
        	 System.out.println("the given string is not palindrome");
         }
	}

}
