package day15;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet hs=new HashSet();
		 Set hds= new HashSet();           
		 HashSet <Integer>gh= new HashSet<Integer>();

		 // adding elements
		 hs.add(100);
		 hs.add("ABCD");
		 hs.add(true);
		 hs.add(null);
		 hs.add(100);
		 hs.add(null);
		 
		 // displaying all elements
		 System.out.println(hs); // output : [null, 100, ABCD, true]   here all duplicates are removed.
		 // size
		System.out.println( hs.size());    // same as ArrayList
		// remove element
		System.out.println(hs.remove(true));  // pass the element value instead of index number
		System.out.println(hs);
		 //
		 
		 

	}

}
