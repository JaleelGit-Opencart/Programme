package day9;

public class Greatings {

// No params No return values
	
	void greatings1()
	{
		System.out.println("HELLO WORLD");
	}
	
// no params but returns values
	
	String greatings2()
	{
		return "HELLO WORLD";
	}
	
// params but no return
	
	void greatings3(String name)
	{
		
		System.out.println("The name is - "+name);
	}
	
//params and return values
	
	String greatings4(String name )
	{
	return ("HELLO "+name);
		
	}
}
