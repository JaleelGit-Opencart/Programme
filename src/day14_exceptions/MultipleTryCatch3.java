package day14_exceptions;

public class MultipleTryCatch3 {

	public static void main(String[] args) {
		
		// null pointer exception - finding the length of null string
		String str=null;
		
		
		try
		{
			System.out.println(str.length());
		}
		catch(ArithmeticException a )
		{
			System.out.println("Arithmetic exception thrown...");
		}
		catch(NumberFormatException b)
		{
			System.out.println("Number format exception thrown...");
		}
		catch(NullPointerException c)
		{
			System.out.println("Null pointer exception thrown...");
		}
		catch(ArrayIndexOutOfBoundsException d)
		{
			System.out.println("Array index exception thrown...");
		}
		
		System.out.println("The execution completed");


	}

}
