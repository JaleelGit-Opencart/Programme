package programs;

public class Day1_LengthOfStringWithout_length {

	public static void main(String[] args) {
		String s="abcd hkjf";
		char a[]=s.toCharArray();
		int count =0;

		for (char x : a)
		{
		count+=1;
		}

		System.out.println("length of string is "+count);

	}

}
