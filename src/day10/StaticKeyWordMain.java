package day10;

public class StaticKeyWordMain {

	public static void main(String[] args) {
		// Point 1 : static methods can use static stuff directly without object
		
				System.out.println(StaticKeyWord.b);              // refering static stuff with class name
				StaticKeyWord.stat();  // calling without object  // refering static stuff with class name

		// Point 2 : static methods can use non-static stuff using object only.
				
				StaticKeyWord skw= new StaticKeyWord();
				System.out.println(skw.b);
				System.out.println(skw.b+" "+skw.a);
				skw.nonstat();
				

				
			}

	}


