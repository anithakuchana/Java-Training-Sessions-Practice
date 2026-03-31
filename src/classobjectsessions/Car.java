package classobjectsessions;

public class Car {
	
	String name;                //Non static properties will store in objects (heap)
	String licenseNumber;
	double price;
	String chasisNumber;
	String color;
	String model;
	static final int wheels =4; //final keyword cannot be reassigned
	//will store in CMA --> Common Memory Allocation

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Car c1 = new Car();
		c1.name = "BMW";
		c1.chasisNumber = "BMW12345";
		c1.price = 45236.23;
		c1.color = "black";
		c1.model = "X5";
		
		//1.  static values always used with class name (Car)
		
		System.out.println(Car.wheels);  // static values always used with class name (Car)

		//2. call directly
		System.out.println(wheels);
		//3. using object reference
		System.out.println(c1.wheels);
//		Car.wheels = 12; --> Final keyword is used and not able to change
		
		System.out.println(c1.name + " " + c1.chasisNumber + " "+ c1.color+" "+ c1.licenseNumber+ " "+ c1.model+ " "+ c1.price+ " "+ Car.wheels);
		System.out.println("----------------------------");
		
		Car c2 = new Car();
		c2.name = "Benz";
		c2.chasisNumber = "Benz12345";
		c2.price = 45785.23;
		c2.color = "White";
		c2.model = "XLE";	
	
		System.out.println(c2.name + " " + c2.chasisNumber + " "+ c2.color+" "+ c2.licenseNumber+ " "+ c2.model+ " "+ c2.price+ " "+ Car.wheels);
		System.out.println("----------------------------");
		
		Car c3 = new Car();
		c3.name = "AUDI";
		c3.chasisNumber = "AUDI4523";
		c3.price = 25785.23;
		c3.color = "Blue";
		c3.model = "Q5";	
		System.out.println(c3.name + " " + c3.chasisNumber + " "+ c3.color+" "+ c3.licenseNumber+ " "+ c3.model+ " "+ c3.price+ " "+ Car.wheels);
		System.out.println("----------------------------");
		
		
		
		
		
	}

}
