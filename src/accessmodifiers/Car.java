package accessmodifiers;

public class Car {

	public String name;
	private int price;
	String color;  //default
	protected int licenceNumber;
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car c = new Car();
		c.name = "BMW";
		c.color = "Red";
		c.price = 2536;
		c.licenceNumber =4528536;
		
		

	}

}
