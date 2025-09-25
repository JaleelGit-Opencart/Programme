package assignmentsANDinterview;

public class Reverse_a_Number {

	public static void main(String[] args) {
		//Method 1 : My own simple method 	
		/*
		int num=12534;
		System.out.print("the reverse number is ");
		while(num>0)
		{
			int reminder=num%10;
			System.out.print(reminder);
			num=num/10;
		}       
		*/
		
	//Method 2 :
			/*
			int num =1264;
			int rev=0;
			while(num!=0)
			{
				rev = rev*10 + num%10;
				num=num/10;
			}
		System.out.println("The reverse number is "+rev);
		*/
			
	//Method 3 : using string buffer
			
		/*	String s1 = String.valueOf(12345);  // converting the integer to string
			StringBuffer sb =new StringBuffer(s1);   //creating stringBuffer object with value s1
		    System.out.println(sb.reverse());            */
		    
			          //OR
			             
		 /*   String s1 =String.valueOf(12345) ;
		    StringBuffer sb=new StringBuffer();
		    sb.append(s1);
		    System.out.println(sb.reverse());         */
			
	//Method 4 : using StringBuilder method
			String s1=String.valueOf(12345);
			StringBuilder sbl=new StringBuilder();
			sbl.append(s1);
			System.out.println(sbl.reverse());

	}

}
