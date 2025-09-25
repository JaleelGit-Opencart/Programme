package assignmentsANDinterview;

public class SumOfDigitsOfNumber {

	public static void main(String[] args) {
		long num =5564598461221L;
		long sum =0;
		while(num>0)
		{
			sum=sum+num%10;
			num=num/10;
			
		}
		System.out.println("The sum of digits is "+sum);
	}

}
