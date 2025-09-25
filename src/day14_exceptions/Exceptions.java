package day14_exceptions;

public class Exceptions {

	public static void main(String[] args) {
		// arithmetic exception:
		/*	
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter your number");
			int num= sc.nextInt();
			double result = 124/num;
			System.out.println("The result is - "+result);
			                                                         */
			// array exception
		/*	
			Scanner sc=new Scanner(System.in);
			int a[]= new int[4];
			System.out.println("Enter your number to insert");
			int num =sc.nextInt();
			System.out.println("enter the position in array");
			int  pos=sc.nextInt();
			
			a[pos]=num;
			System.out.println("The new element is - "+num);        */
			
			// number format exception
			String s= "WELCOME";
			int i=Integer.parseInt(s);
			System.out.println(i);

	}

}
