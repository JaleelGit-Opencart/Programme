package day9;

public class ThisKeyWord {
	
	int a,b;
	// method
	void setdata(int a,int b)
	{
		this.a=a;
		this.b=b;
	}
	
	// constructor
	ThisKeyWord(int a, int b)
	{
		this.a=a;
		this.b=b;
	}
	void print()
	{
		System.out.println(a+b);
	}


	public static void main(String[] args) {
		
		ThisKeyWord sum=new ThisKeyWord(56,89);
		//sum.setdata(20, 30);
		//sum.print();
		sum.print();
	}

}
