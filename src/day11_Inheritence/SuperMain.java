package day11_Inheritence;

import day11_Inheritence.Super.dog;

public class SuperMain {

	public static void main(String[] args) {
		// without super key word
		dog objj=new dog();
		System.out.println(objj.color);
		objj.eat();
		
		// with super key word
		 
		System.out.println(objj.color);    // WHITE
        // with super key word
		objj.eat();
	}

}
