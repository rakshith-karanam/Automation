package Oops;

public class Employee {
	int EmpId; 
	String EName;
	String EJob;
	int ESal;
	
	Employee(String EName, int EmpId, String EJob, int ESal)
	{
		this.EName = EName;
		this.EmpId = EmpId;
		this.EJob = EJob;
		this.ESal = ESal;
	}
	
	void Display() {
		System.out.println("Emploee Id is " + EmpId);
		System.out.println("Emploee Name is " + EName);
		System.out.println("Emploee Job is " + EJob);
		System.out.println("Emploee Salary is " + ESal);
	}
	
	void Show() {
		System.out.println("Next Employee Data is");
		
	}

	public static void main(String[] args) {
		Employee Emp1 = new Employee("Rakshith", 012, "Manual Tester", 35000);
		Emp1.Display();
		Emp1.Show();
		
		Employee Emp2 = new Employee("Rahul", 013, "Python Developer", 45000);
		Emp2.Display();
		Emp2.Show();
		

	}

}
