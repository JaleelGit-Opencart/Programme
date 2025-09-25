package day6;

public class ObjectArray {

	public static void main(String[] args) {
		Object a[]=new Object[5];
		a[0]=100;
		a[1]="hsdgjd";
		a[2]=true;
		a[3]='h';
		a[4]=200.5654;
	System.out.println(a[4]);
	
// by using classic for loop
	
	for(int x=0; x<a.length ; x++)
	{
		System.out.println(a[x]);
	}
		
//using enhanced for loop
	
	for (Object y : a)
	{
		System.out.println(y);
	}

	}

}
