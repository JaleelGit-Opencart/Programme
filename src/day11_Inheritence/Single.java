package day11_Inheritence;

class A
{
	int a=10;
	void m1()
	{
		System.out.println(a);
	}
}

class B extends A      // making class A parent of class B 
{
     int b=20;
     void m2()
     {
    	 System.out.println(b);
     }

}


public class Single {

	public static void main(String[] args) {
		
	// 	A obj_a=new A();     //object can access class A only
		B obj_b=new B();     // object can access both classes A and B 
		obj_b.m1();

	}

}
