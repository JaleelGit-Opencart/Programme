package day11_Inheritence;
class Bank
{
	 double ROI()
	 {
		 return 0.0;
	 }
}

class ICICI extends Bank
{
	 double ROI()
	 {
		 return 9.1;
	 }
}

class SBI extends Bank 
{
	 double ROI()
	 {
		 return 8.4;
	 }
}
public class Overriting {
	
 
 
	public static void main(String[] args) {
		Bank bn=new Bank();
		ICICI ici=new ICICI();
		SBI sbi = new SBI();
		
		System.out.println(bn.ROI());   //0.0
		System.out.println(ici.ROI());   // 9.1
		System.out.println(sbi.ROI());  // 8.4
		   
	}

}
