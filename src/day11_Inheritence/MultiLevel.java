package day11_Inheritence;

class A1
{
	int a=10;
	void n1()
	{
		System.out.println(a);
	}
}

class B1 extends A1      // making class A1 parent of class B1 
{
     int b=20;
     void n2()
     {
    	 System.out.println(b);
     }

}


class C1 extends B1      // making class B1 parent of class C1 
{
     int b=20;
     void n3()
     {
    	 System.out.println(b);
     }

}


public class MultiLevel {

	public static void main(String[] args) {
		
		C1 obj_c1=new C1();
		obj_c1.n1();
		obj_c1.n2();

	}

}
