package day14_exceptions;

public class MultipleTryCatch2 {

	public static void main(String[] args) {
		// Number format Exception - converting string to int
		String s="dhjh";
		
		
		try
		{
			Integer.parseInt(s);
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
