package Oops;
class Animal{
	void Eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{
	void Bark() {
		System.out.println("Dog is barking");
	}
}
public class Inheritance {

	public static void main(String[] args) {
		Dog Obj = new Dog();
		Obj.Eat();
		Obj.Bark();

	}

}
