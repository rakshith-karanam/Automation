package CoreJava;

public class Operators {

	public static void main(String[] args) {
		// Arithmetic operators
		int a = 20;
		int b = 40;
		System.out.println(a + b);
		System.out.println(a - b);
		System.out.println(a / b);
		System.out.println(a * b);
		System.out.println(a % b);
		 
		// Comparison operators
		System.out.println(a > b);
		System.out.println(a < b);
		System.out.println(a != b);
		System.out.println(a == b);
		
		// Logical operators
		boolean P = true;
		boolean q = false;
		System.out.println(P && q);
		System.out.println(P || q);
		System.out.println(! P);
		System.out.println(! q);
		
		// Increment and decrement
		int i = 10;
		i ++;
		System.out.println(i); // 11
		i --;
		System.out.println(i); // 10
		i += 5;
		System.out.println(i); // 15
		++ i;
		System.out.println(i); // 16
		i = i + 2;
		System.out.println(i); // 18
		i -= 1;
		System.out.println(i); // 17
		



	}

}
