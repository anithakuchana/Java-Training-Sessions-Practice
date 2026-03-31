package OOP_Inheritence;

public class Car extends Vehicle{
	
	public int miniSpeed = 100;
	
	public void start() {
		System.out.println("Car --- Start parent...");
	}
	
	public void stop() {
		System.out.println("Car --- stop parent...");
	}
	
	
	public void refuel() {
		System.out.println("Car --- refuel parent...");
	}

	@Override
	public void engine() {
		System.out.println("Car --- Engine.");
	}
	
	
	//final method cannot be overriden
	public final void parts() {
		System.out.println("Car --- parts");
	}
	//This method is not overriden -- called as Method Hiding
	public static void billing() {
		System.out.println("Car ---- billing");
	}

	private void payment() {
		System.out.println("Car ----- Payment");
	}
	
	
	
}
