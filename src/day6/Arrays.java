package day6;


public class Arrays {

	public static void main(String[] args) {
//declaring an array (method 1)
	//syntax : datatype
		int a[] = new int[5];  // or int []a=new int[5];
		
//declaring an array (method 2)
		int b[]= {100,200,300,400,500};

//declaring the values (for method 1)
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;

// length of array
		System.out.println(a.length);
		
//extracting a single value
		System.out.println(a[2]);

// printing all array values (by using arrays.toString())
		System.out.println(java.util.Arrays.toString(a));

// printing all values (by using for loop)
		int i;
		for (i=0;i<5;i++)   // for(i=0;i<a.length;a++)
		{
			System.out.println(a[i]);
		}
		
// printing all values (by using enhanced for loop )
		for (int x : a)
		{
			System.out.println(x);
		}
	}

}
