package day11_Inheritence;

public class Super {

	class animal
	{
		String color = "BLACK";
		void eat()
		{
			System.out.println("eating.....");
		}
	}
	
	class dog extends animal
	{
		String color= "WHITE";
				void eat()
				{
					System.out.println(super.color);
					System.out.println("eating buiscuit");
					super.eat();
				}
				
				
	}
}
