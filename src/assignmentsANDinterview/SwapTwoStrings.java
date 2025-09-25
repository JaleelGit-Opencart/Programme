package assignmentsANDinterview;

public class SwapTwoStrings {

	public static void main(String[] args) {
		String s1="ABC";
        String s2="XYZ";
        String s3;
        System.out.println("Before swap, the strings are  "+"s1 = "+s1+" and "+"s2 = "+s2);
        s3=s1;
        s1=s2;
        s2=s3;
        System.out.println("After swap, the strings are  "+"s1 = "+s1+" and "+"s2 = "+s2);
	}

}
