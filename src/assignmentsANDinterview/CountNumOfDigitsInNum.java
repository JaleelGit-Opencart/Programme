package assignmentsANDinterview;

public class CountNumOfDigitsInNum {

	public static void main(String[] args) {
		int num=1235;
		int count=0;
		while(num>0)
		{
			num=num/10;
			count++;
			
		}
             System.out.println(count);
	}

}
