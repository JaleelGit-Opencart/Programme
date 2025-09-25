package day15;

import java.util.HashMap;
import java.util.Map;

public class HashMapSample {

	public static void main(String[] args) {
		
		HashMap hm=new HashMap();
		Map m = new HashMap();
		// speccifying integer : String as key : value type(mostly used.)
		HashMap<Integer, String> var = new HashMap<Integer, String>();  
		
		// adding pairs
		var.put(101, "JOHN");
		var.put(102, "KENITH");
		var.put(103, "ROY");   // duplicating the value allowed
		var.put(104, "MARIO");
		var.put(101, "SARITA");   // duplicating the key 101.(over writes the old value of 101)
		
       // printing all elements
		System.out.println(var);  // {101=SARITA, 102=KENITH, 103=ROY, 104=MARIO}. value of duplicate key is over written with new value
		
		//size
		System.out.println(var.size());
		
		// reading single value
		System.out.println(var.get(103));
		
		// removing the pair
		var.remove(101);         // removes all 101 pairs if duplicates there
		var.remove(103);
		System.out.println("after removing 101 duplicate - "+var);
		
		// printing all key values
		System.out.println(var.keySet());
		
		// printing all values.
		
		for ( Object x : var.keySet())
		{
			System.out.println(x+" "+var.get(x));
			
		}

		// clearing all elements in hashmap
		var.clear();
		System.out.println("After removing all "+var);
	}

}
