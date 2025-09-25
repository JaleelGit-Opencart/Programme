package day6;

public class TwoDimArray {

	public static void main(String[] args) {
  //declaring two dim array (method 1)
		int a[][]=new int[2][2];
//declaring two dim array (method 2)
		int [][]b= new int [2][2];
//declaring two dim array (method 3)
		int []f[]=new int [2][2];
		
//declaring two dim array (method 4)
		int d[][]= {{500,600},{700,800}};
//inserting the values (in fixed array)
		a[0][0]=100;
		a[0][1]=200;
		a[1][0]=300;
		a[1][1]=400;

//length of array
	//	System.out.println(a.length);
	//	System.out.println(a[0].length);
		
// printing all the values of array
	for( int r=0; r<a.length ;r++)
		{
			for(int c=0 ; c<a[r].length ; c++)
			{
				System.out.print(a[r][c]+"  ");
			}
			System.out.println();      
			
// printing all values using enhanced for loop
			
			for(int x[]:d)
			{
				for(int y : x)
				{
					System.out.print(y+"  ");
				}
				System.out.println();
			}
		}

	}
}


