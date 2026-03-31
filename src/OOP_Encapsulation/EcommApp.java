package OOP_Encapsulation;

public class EcommApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Customer c1 = new Customer("Anitha", 25, 12, "Aldie");
		
		System.out.println(c1.getName());
		System.out.println(c1.getAge());
		System.out.println(c1.getCustomerId());
		System.out.println(c1.getCity());
	
		System.out.println("---------------------");
		//update the values
		c1.setAge(26);
		c1.setCity("Herndon");
		
		System.out.println(c1.getName());
		System.out.println(c1.getAge());
		System.out.println(c1.getCustomerId());
		System.out.println(c1.getCity());
		
	}

}
