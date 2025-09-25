package day13;

public class WrapperClasses {

	public static void main(String[] args) {
// declaring premitive type variable. (we cannot access methods)
		int a=10;
		System.out.println(a);   //10
		
// declaring wrapper class variable (we can access methods)
		Integer iff=10;
		System.out.println(iff);    //10
		
// Autoboxing
		
		// primitive data types
		byte b=12;
		short s=45;
		int i=41;
		long l=456;
		float f=90.25F;
		double d=59.15;
		char c= 'A';
		boolean bn=true;
		// corresponding object types
		Byte b_obj=b;
		Short s_obj=s;
		Integer i_obj= i;
		Long l_obj=l;
		Float f_obj=f;
		Double d_obj=d;
		Character c_obj=c;
		Boolean bn_obj=bn;
		
		// printing object variables:
		System.out.println(b_obj);
		System.out.println(s_obj);
		System.out.println(i_obj);
		System.out.println(l_obj);
		System.out.println(f_obj);
		System.out.println(d_obj);
		System.out.println(c_obj);
		System.out.println(bn_obj);
		
//Unboxing
		
		byte b_pri=b_obj;
		short s_pri=s_obj;
		int i_pri=i_obj;
		long l_pri=l_obj;
		float f_pri=f_obj;
		double d_pri=d_obj;
		char c_pri=c_obj;
		boolean bn_pri=bn_obj;
		
		// printing primitive values:
		
		System.out.println();
		System.out.println(b_pri);
		System.out.println(s_pri);
		System.out.println(i_pri);
		System.out.println(l_pri);
		System.out.println(f_pri);
		System.out.println(d_pri);
		System.out.println(c_pri);
		System.out.println(bn_pri);
	}

}
