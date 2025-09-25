package day12;

public class XYZ extends GHI implements ABC, DEF 

{
	
	public void m2() {
		
		System.out.println("This is interface DEF");
		
		
	}

	
	public void m1() {
		System.out.println("This is interface ABC");
	
	}
	
	public static void main(String[] args) {
		
     XYZ obj= new XYZ();
     System.out.println(obj.i);
     System.out.println(obj.j);
     System.out.println(obj.k);
     obj.m1();
     obj.m2();
     obj.m3();
	
		
	}

}
