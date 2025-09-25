package day5;

public class continue_statement {

	public static void main(String[] args) 
	{
// print from 1 to 10 skipping 4
	/*	int i;
		for (i=1;i<=10;i++)
		{
			if(i==4)
			{
				continue;
			}
			System.out.println(i);
		}    */
		
// skip 3,4,7
		
		int i;
		for(i=1;i<=10;i++)
		{
			if(i==3 || i==4 || i==7)
			{
				continue;
			}
			System.out.println(i);
		}

	}

}
