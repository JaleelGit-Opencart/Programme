package day11_Inheritence;

class class1           // parent
{
   void method1()      
   {
	   System.out.println("method1");
   }
   
   void method2()
   {
	   System.out.println("method2");
   }
}

class class2 extends class1        // child
{
  void method1()                  // overriting of method1 
  {
	  System.out.println("method3");
  }
  
  void method2(int i)            // overloading of method2
  {
	  System.out.println("method2  "+i);
  }
}
public class OverriringAndOverloading {

	public static void main(String[] args) {
		class1 cls1=new class1();
		class2 cls2=new class2();
		
		cls1.method1();
		cls1.method2();
		cls2.method1();
		cls2.method2();
		cls2.method2(56);

	}

}
