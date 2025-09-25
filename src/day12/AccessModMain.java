package day12;

import day13.AccessMod;

/*class AccessModChild extends AccessMod
{
	void meth()
	{
		System.out.println("This is child class in another package.");
	}
}   */

public class AccessModMain extends AccessMod {

	public static void main(String[] args) {
	
		AccessModMain ac=new AccessModMain();
	//	AccessModChild am=new AccessModChild();
		ac.m1();
		
		
		
	}

}
