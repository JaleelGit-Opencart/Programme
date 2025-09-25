package day15;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
	//	ArrayList ac = new ArrayList();
		List ac= new ArrayList();
	//	ArrayList <String>sd = new ArrayList<String>();
	// Adding elements
		
		ac.add(100);
		ac.add(20.56);
		ac.add(true);
		ac.add(100);
		ac.add(null);
		ac.add(null);
	// length of array
		
		System.out.println(ac.size());
		
	// print all emelents 
		System.out.println(ac);
		
	// remove one element
		ac.remove(2);
	System.out.println(ac);
	
	// inserting a value.
	ac.add(2, "ABC");
	System.out.println("after insertion - "+ac);
	
	// get the value
	System.out.println(ac.get(3));

	//read all values - enhanced for loop
	
	for(Object x : ac)
	{
		System.out.println(x);
	}
	
	// clear all elements.
	ac.clear();
	System.out.println("After removing elements"+ac);
	}

}
