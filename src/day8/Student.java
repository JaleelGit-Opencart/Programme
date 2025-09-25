package day8;

public class Student {

String vil_name;
int popul;
int pin;

//method to display the data
void show()
{
	System.out.println("the village name -"+" "+vil_name);
	System.out.println("the village popularity -"+" "+popul);
	System.out.println("the village pin -"+" "+pin);
}

//method to set data using method

void setData(String name, int num, int pinn)
{
	vil_name = name;
	popul= num;
	pin=pinn;
}
    
//method to set data using constuctor

Student(String name, int num, int pinn)
{
	vil_name = name;
	popul= num;
	pin=pinn;
}    
}
