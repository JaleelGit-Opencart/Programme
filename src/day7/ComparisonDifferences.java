package day7;

public class ComparisonDifferences {
	public static void main (String[] args)
	{
//CASE 1 : creating strings with premitive type and comparing strings
	/*	
		String s1 = "welcome";
		String s2 = "welcome";
		System.out.println(s1==s2);           //true
		System.out.println(s1.equals(s2));    //true     */
		
//CASE 2 : creating strings with non-premitive type and comparing strings
	/*	
		String s1 = new String("welcome");
		String s2 = new String("welcome");
		System.out.println(s1==s2);            //false always
		System.out.println(s1.equals(s2));      //true         */
	
//CASE 3 : 
		
	/*	String s1 = "welcome";
		String s2 = new String("welcome");
		String s3 = s2;
		System.out.println(s1==s2);          // false
		System.out.println(s2==s3);          //true
		System.out.println(s3==s1);          //false
		System.out.println(s1.equals(s2));   //true
		System.out.println(s2.equals(s3));   //true
		System.out.println(s3.equals(s1));   //true       */
	}

}
