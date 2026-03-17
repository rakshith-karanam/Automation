package Oops;

public class MethodOverridingChildClass extends MethodOverridingParentClass{ 
	public void myMethod() {
		System.out.println("I am method from child class");
	}

	public static void main(String[] args) {
		/* when parent class reference refers to the parent class object
		 * Then the method of child class (overriden method) is called. 
		 */
		MethodOverridingParentClass Obj = new MethodOverridingParentClass(); 
		Obj.myMethod(); 
		
		/* when parent class reference refers to the child class object
		 * Then the method of child class (overriding method) is called.
		 * This we call as runtime polymorphism.
		 */ 
		MethodOverridingParentClass obj = new MethodOverridingChildClass(); 
		obj.myMethod();
		

	}

}
