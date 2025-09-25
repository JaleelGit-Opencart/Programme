package day11_Inheritence;

class parent
{
	void j(int i)
	{
		i=70;
		System.out.println(i);
	}
}

class child1 extends parent
{
  void k()
  {
	  System.out.println(100);
  }
}

class child2 extends parent
{
  void l()
  {
	  System.out.println(8000);
  }

}
public class Heirarchy {

	public static void main(String[] args) {
		
		child1 ch1=new child1();
		child2 ch2=new child2();
		
		
		ch1.k();
		ch1.j(20);
		
		ch2.l();
		ch2.j(90);

	}

}
