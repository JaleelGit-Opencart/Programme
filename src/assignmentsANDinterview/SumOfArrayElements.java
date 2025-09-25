package assignmentsANDinterview;

public class SumOfArrayElements {

	public static void main(String[] args) {
		int a[] = new int [5];
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		 int sum =0;
//using classic for loop
		for (int i=0;i<a.length ;i++)
		{
			sum=sum+a[i];
		}
		System.out.println(sum); 
		
//by using enhanced for loop
		for(int x : a)
		{
			sum=sum+x;
		}
		System.out.println("The sum of elements is "+sum);

	}

}
