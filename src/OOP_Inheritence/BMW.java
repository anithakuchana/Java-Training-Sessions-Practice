package OOP_Inheritence;

public class BMW extends Car{

	//method overriding : if parent and child has the same method 
	//1. name should be same
	//2. same number of parameters
	//3. same return type
	//ploymorphism: dynamic (Run Time)
	//super: super is used to call the parent class properties
	//this: this is used to call same class methods/variables
	
	public int minSpeed = 200;
	
	@Override
	public void start() {
		System.out.println("BMW --- start Car");
		super.start(); //when ever child class wants to access the parent class properties, Super is used
		System.out.println("BMW --- start logic");
		System.out.println(super.miniSpeed); //access parent class property
	
	}
	
	public void dashboard() {
		System.out.println(super.miniSpeed);
		System.out.println(miniSpeed);
		super.start();
	}
	
	public void autoParking() {
		System.out.println("BMW --- Auto Parking");
	}
	
	@Override
	public void engine() {
		System.out.println("BMW --- Engine");
	}
	
	
	public static void billing() {
		System.out.println("BMW ---- billing");
	}
	
	private void payment() {
		System.out.println("Car ----- Payment");
	}
	
}
