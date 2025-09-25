package day7;

public class StringMethods {
public static void main (String[] args)
{
   
   String s1 = "congratulations";
   String s2 = "Inspiration";
   String s3 = "Motivation"; 
   String s4 = "     London hsdjhd   ";
   String s5 = "CONGRATULATIONS";
   String s6 = "welcome to selenium world. selenium is free";
   
// length()
   
   System.out.println(s1.length());
   System.out.println();
   
//concat()
   
   System.out.println(s1+s2);              //traditional method
   System.out.println(s1+s2+s3);
   System.out.println(s1.concat(s2));	  // concat method
   System.out.println(s1.concat(s2).concat(s3));
   System.out.println();
   
//trim()
   
   System.out.println(s4.trim());
   System.out.println();
   
//charAt()
   System.out.println(s1.charAt(2));
   System.out.println();
   
//contains()
   System.out.println(s2.contains("spi"));
   System.out.println();
   
//equals and equalsIgnoreCase
   System.out.println(s1.equals(s5));
   System.out.println(s1.equalsIgnoreCase(s5));
   System.out.println();
   
//replace()
   //System.out.println(s6.replace('e','*' ));
    System.out.println(s6.replace("selenium", "******"));
    
//substring()
    System.out.println(s2.substring(0, 4));  // insp
    
//split()
    String s7[]=s2.split("r");
    System.out.println("the split words are"+" "+s7[0]+"  "+s7[1]);
   
//toUpperCase and toLowerCase()
    System.out.println(s1.toLowerCase());
   
}
}
