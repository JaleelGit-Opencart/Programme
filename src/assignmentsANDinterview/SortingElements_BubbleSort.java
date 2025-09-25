

package assignmentsANDinterview;
import java.util.Arrays;
public class SortingElements_BubbleSort {

	public static void main(String[] args) {
		int a[]= {45,98,26,985,126,85,184,8,612};
		System.out.println("Array elements before sorting "+Arrays.toString(a));
		int n =a.length;
		for (int x=0; x<n-1 ; x++)
		{
			for(int y=0; y<n-1 ;y++)
			{
				if(a[y]>a[y+1])
				{
					int temp = a[y];
					a[y]=a[y+1];
					a[y+1]=temp;
				}
			}
		}
		System.out.println("Array elements after sorting "+Arrays.toString(a));
		

	}

}
