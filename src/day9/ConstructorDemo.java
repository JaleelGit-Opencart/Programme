package day9;

public class ConstructorDemo {
// variables
	
	int num,age;
	String name;

//Default Constructor (takes no parameters)
/*	
	ConstructorDemo()
			{
				num=10;
				age=25;
				name="JACK";
			}
	                               */
// Parameterized constructor 
	
	ConstructorDemo(int pnum,int page, String pname)
	{
		num=pnum;
		age=page;
		name=pname;
	}
	
	void display()
	{
		System.out.println("The details of person - ");
		System.out.println(num+" "+age+" "+name);
	}
	
}
