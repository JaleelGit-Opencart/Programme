package day14_exceptions;

public class CheckedExceptions {

	public static void main(String[] args) throws InterruptedException{
		System.out.println("The programe started");
		System.out.println("The programe is in progress....");
		
		Thread.sleep(5000);
		
		/*
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		*/
		System.out.println("The programe completed");
		System.out.println("The programe terminated");

	}

}
