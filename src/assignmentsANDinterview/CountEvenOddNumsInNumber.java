package assignmentsANDinterview;

public class CountEvenOddNumsInNumber {

	public static void main(String[] args) {
		int num=1582;
		int count1=0;
		int count2=0;
		int reminder;
		while(num>0)
		{
			reminder=num%10;
			if(reminder%2==0)
			{
				count1=count1+1;
			}else
			{
				count2=count2+1;
			}
			num=num/10;
			
		}
		System.out.println("The number of even digits in number is  "+count1+" and The number of even digits in number is  "+count2);

	}

}
