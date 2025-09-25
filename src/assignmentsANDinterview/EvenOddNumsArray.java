package assignmentsANDinterview;

public class EvenOddNumsArray {

	public static void main(String[] args) {
		int a[] = {1,2,3,4,5,6};
		
// using classic for loop
	/*	for (int i=0; i<a.length; i++)
		{
			if(a[i]%2!=0)
			{
				System.out.println(a[i]);
			}
		}  */
		
//using enhanced for loop
		System.out.println("the odd numbers are ");
		for (int x : a)
		{
			if(x%2!=0)
			{
				System.out.println(x);
			}
		}

	}

}
