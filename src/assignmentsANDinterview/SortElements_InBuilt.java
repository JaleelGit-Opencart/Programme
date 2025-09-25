package assignmentsANDinterview;

import java.util.Arrays;
import java.util.Collections;

public class SortElements_InBuilt {

	public static void main(String[] args) {
		Integer a[]= {30,50,6,82,12,65,78};
		System.out.println("Array elements before sorting  "+Arrays.toString(a));
// method 1 : using parallelSort()
		Arrays.parallelSort(a);  
// method 2 : using sort()
		Arrays.sort(a);
// method 3 : using reverseOrder()
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println("Array elements after sort "+Arrays.toString(a));

	}

}
