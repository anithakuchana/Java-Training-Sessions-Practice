package OOP_Inheritence;

public class TestCar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		BMW b = new BMW();
		b.start();
		b.autoParking();
		b.stop();
		b.refuel();
		b.engine();
		b.parts();
		BMW.billing();
		System.out.println(b.minSpeed);
		
		System.out.println("---------------");
		
		Car c =new Car();
		c.start();
		c.stop();
		c.refuel();
		c.engine();
		c.parts();
		c.billing();
		
		System.out.println("---------------");
		
		Audi a = new Audi();
		a.start();
		a.stop();
		a.refuel();
		a.theftSafety();
		c.engine();
		Audi.billing();
		System.out.println("---------------");
	
	//child class object can be refered by parent class reference variable
	//Top Casting
	
	Car c1 = new BMW();
	
	c1.start();
	c1.stop();
	c1.engine();
	c1.refuel();
	c1.parts();
	BMW.billing();
	
	
	System.out.println("---------------");
	
	
	Car c2 = new Audi();
	c2.start();
	c2.engine();
	c2.stop();
	
	System.out.println("---------------");

	Vehicle v1 = new Car();
	v1.engine();
	
	
	System.out.println("---------------");
	Vehicle v2 = new BMW();
	v2.engine();
	
	
	
	
	}
}
