package day10;

public class Encapsulation {

	private int acc_num;
	private String name;
	private int salary;
	
// Setter and Getter for acc_num
	
	public void setAcc_num(int acc_num)
	{
		this.acc_num = acc_num;
	}
	
	public int getAcc_num()
	{
		return acc_num;
	}
	
// Setter and Getter for name
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public String getName()
	{
		return name;
	}
	
// Setter and Getter for salary
	
	public void setSalary(int salary)
	{
		this.salary=salary;
	}
	
	public int getSalary()
	{
		return salary;
	}
}
