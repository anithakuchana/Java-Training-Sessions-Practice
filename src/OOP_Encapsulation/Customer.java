package OOP_Encapsulation;

public class Customer {
	
	private String name;
	private int age;
	private int customerId;
	private String city;
	
	//public constructor
	public Customer(String name, int age, int customerId, String city) {
		
		this.name = name;
		this.age = age;
		this.customerId = customerId;
		this.city = city;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	
	
	
}
