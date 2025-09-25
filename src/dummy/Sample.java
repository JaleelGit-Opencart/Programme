package dummy;

import java.util.Scanner;

public class Sample {

	public static void main(String[] args) {

// 1. using FOR loop
		/*	
	// 1.a using charAt(), length() giving string:

		String s="SHAIK ABDUL JALEEL", rev="";
				int len= s.length();
				for (int i =(len-1) ; i>=0 ; i--)
				{
				 rev=rev+s.charAt(i);

				}
				System.out.println("reverse string is "+rev);
                                                                
  // 1.b using charAt() length() reading from scanner
	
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
		                                                  */
		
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
		
		
	}

}
