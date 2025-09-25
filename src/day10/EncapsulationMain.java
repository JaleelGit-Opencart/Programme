package day10;

public class EncapsulationMain {

	public static void main(String[] args) {
		
	Encapsulation info=	new Encapsulation();
	info.setAcc_num(4567);
	info.setName("HARRY");
	info.setSalary(45860);
	
	System.out.println("The info of employee is");
	System.out.println("Acc num - "+info.getAcc_num());
	System.out.println("Acc num - "+info.getName());
	System.out.println("Acc num - "+info.getSalary());
	
	

	}

}
