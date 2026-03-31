package superpackage;

public class Car {
	
	public final int minSpeed = 100;
	
	
	
	public Car(int a) {
		System.out.println("Car --- one constructor"+ a);
	}
	
	public Car() {
		System.out.println("Car --- DEfault constructor");
	}
	
	public Car(int a, int b) {
		System.out.println("Car --- two parameter constructor"+ a+b);
	}
	
	public void start() {
		System.out.println("Car ---- start");
	}
	

}
