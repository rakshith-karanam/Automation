package Oops;
//Parent Class (Base Class)
class Product{
	
	// Common properties for all products
	String brand;
	String type;
	int price; 
	int dealprice; 
	int rating;
	int yousave;
	
	// Constructor to initialize Product details
	Product(String brand, String type, int price, int dealprice, int rating){
		this.brand = brand;
		this.type =type;
		this.price = price; 
		this.dealprice = dealprice; 
		this.rating = rating; 
		this.yousave = price - dealprice; 
	}
	
	// Method to display common product details
	void DisplayProduct() {
		System.out.println("Brand: " + brand);
		System.out.println("Type: " + type);
		System.out.println("Price: " + price);
		System.out.println("Deal Price: " + dealprice);
		System.out.println("Rating: " + rating);
		System.out.println("You Save: " + yousave);
	}

}

//Child Class 1 (Inheritance Example)
class ElectronicItem extends Product{
	
	// Additional properties specific to electronic items
	int warrantyInMonths;
	String model;
	String color;
	int internalstorage; 
	int ram;
	
	// Constructor calling Parent constructor using super()
	ElectronicItem(String brand, String type, int price, int dealprice, int rating, String model, String color, int internalstorage, int ram){
		// Calling parent constructor
		super(brand, type, price, dealprice, rating);
		// Initializing child class variables
		this.model = model;
		this.color = color;
		this.internalstorage = internalstorage;
		this.ram = ram;
	}
	
	 // Method Overriding (Runtime Polymorphism)
	void DisplayProduct() {
		
		// Calling parent method
		super.DisplayProduct();
		
		// Displaying child-specific details
		System.err.println("Model: " + this.model);
		System.out.println("Color: " + this.color);
		System.out.println("Internal Storage: " + this.internalstorage + " GB");
		System.out.println("Ram: " + this.ram + " GB");
	}
	
	// Setter method (Encapsulation)
	void setWarranty(int warrantInMonths) {
		this.warrantyInMonths = warrantInMonths; 
	}
	
	// Getter method
	int getWarranty() {
		return this.warrantyInMonths;
	}
	
}

//Child Class 2 (Another Inheritance Example)
class GroceryItem extends Product{
	
	// Additional property for grocery items
	int expiryDate;
	
	 // Constructor calling parent constructor
	GroceryItem(String brand, String model, int price, int dealprice, int rating){
		super(brand, model, price, dealprice, rating); 
		
	}
	
	// Setter method
	void setExpiryDate(int expiryDate) {
		this.expiryDate = expiryDate; 
	}
	
	// Getter method
	int getExpiryDate() {
		return this.expiryDate;
	}
}


//Main Class
public class Inheritance2 {

	public static void main(String[] args) {
		
		 // Creating Electronic Item object
		ElectronicItem M1 = new ElectronicItem("Apple", "Modile", 100000, 95000, 4, "I Phone 16 Pro", "Bule", 256, 8);
		M1.setWarranty(12);   // Setting warranty
		M1.DisplayProduct();  // Display details
		
		System.out.println("Warranty " + M1.getWarranty() + " Months");
		
		System.out.println("---------------------");
		
		// Creating another Electronic Item object
		ElectronicItem L1 = new ElectronicItem("Dell", "Loptap", 65000, 63000, 4, "Dell 15", "Bule", 256, 8);
		L1.setWarranty(24);
		L1.DisplayProduct();
		
		
		System.out.println("Warranty " + L1.getWarranty() + " Months");
		
        System.out.println("---------------------");
		
        // Creating Grocery Item object
        GroceryItem G1 =  new GroceryItem("Vijaya", "Milk", 40, 30, 4);
		G1.setExpiryDate(7);
		G1.DisplayProduct();
		
		
		System.out.println("Epiry Date " + G1.getExpiryDate() + " Days");
	}

}
