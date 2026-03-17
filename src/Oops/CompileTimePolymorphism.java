package Oops;

public class CompileTimePolymorphism {
    void myMethod(int a) {
    	System.out.println("Value of a is " + a);
    }
    void myMethod(int a, int b) {
    	System.out.println("Value of a is " + a + " and value of b is " + b);
    }
    void myMethod(String a) {
    	System.out.println(a);
    }
	public static void main(String[] args) {
		CompileTimePolymorphism Obj = new CompileTimePolymorphism(); 
		Obj.myMethod(2);
		Obj.myMethod(3, 4);
		Obj.myMethod("Rakshith");

	}

}
