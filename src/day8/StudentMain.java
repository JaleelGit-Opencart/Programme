package day8;



public class StudentMain {

	public static void main(String[] args) {
		         // setting data using constructor
		
				Student obj= new Student("Hyd", 785, 8496);           // automatically invoked
				obj.show();                                           // calling show method
				System.out.println();
				
				// setting data using variables
				
				obj.vil_name="BENGALURU";
				obj.popul=546;
				obj.pin=5861;
				 obj.show();                       // calling show method
				 System.out.println();
				 
				 // setting data using method
				 
				 obj.setData("KURNOOL", 78, 785);
				 obj.show();                        // calling show method
				

}
}
