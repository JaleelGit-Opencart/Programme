package programs;

import java.util.Scanner;

public class Day1_ReverseString {

	public static void main(String[] args) {
		/*

		// using charAt(), length() giving string:

				String s="SHAIK ABDUL JALEEL", rev="";
						int len= s.length();
						for (int i =(len-1) ; i>=0 ; i--)
						{
						 rev=rev+s.charAt(i);

						}
						System.out.println("reverse string is "+rev);
		                                                             
		//  using charAt() length() reading from scanner
			
				String s, rev="";
				int len;
				Scanner sc= new Scanner(System.in);
				System.out.println("Enter your string");
				s=sc.next();
				len=s.length();

				for (int i =(len-1) ; i>=0 ;i--)
				{
				rev=rev+s.charAt(i);
				}
				System.out.println("reverse sring is "+rev);
				                                                     
				
		//using toCharArray() , length() giving string:

				String s= "HARRY ABCD DEF", rev="";
				char a[]=s.toCharArray();
				int len=a.length;

				for (int i=(len-1) ; i>=0 ;i--)
				{
				 rev=rev+a[i];
				}

				System.out.println("reverse string is "+rev);
				                                                  
				
		//using toCharArray() , length() reading from scanner

				String s, rev="";
				int len;
				Scanner sc= new Scanner(System.in);
				System.out.println("Enter your string.... "); 
				s=sc.next();
				char a[]=s.toCharArray();
				len= a.length;

				for (int i=(len-1) ; i>=0 ;i--)
				{
				rev=rev+a[i];

				}

				System.out.println("reverse string is "+rev);
				                                                  
			
		// using string buffer clas giving string 
			StringBuffer sb= new StringBuffer();
			sb.append("Java");
			System.out.println(sb.reverse());               */
			
		// using StringBuffer() class reading from Scanner.
			
			StringBuffer sb = new StringBuffer();
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your string");
			String s=sc.next();
			sb.append(s);
			System.out.println("reverse string is "+sb.reverse());
				
			}

	}


