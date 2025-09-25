package day12;


class finalvariable
{
	
		int i =110;
		final int j=65;   // declaring final variable
	
}

public class Final_Variable {

	public static void main(String[] args) {
		
      finalvariable var= new finalvariable();
       var.i=200;
      // var.j=89;   // cannot change
       System.out.println(var.i);
       System.out.println(var.j);
	}

}
