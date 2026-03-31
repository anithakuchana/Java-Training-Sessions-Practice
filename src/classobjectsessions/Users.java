package classobjectsessions;

public class Users {
	
	String name;
	int age;
	String city;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Users u1 = new Users();
		u1.name = "Anu";
		u1.age = 25;
		u1.city = "ashburn";
		
		Users u2 = new Users();
		u2.name = "lucky";
		u2.age = 35;
		u2.city = "herndon";
		
		Users u3 = new Users();
		u3.name = "aaru";
		u3.age = 1;
		u3.city = "aldie";

		Users u4 = new Users();
		u4.name = "Amrutha";
		u4.age = 15;
		u4.city = "light";
		
		
		System.out.println(u1.name + " "+ u1.age+ " "+ u1.city);
		System.out.println(u2.name + " "+ u2.age+ " "+ u2.city);	
		System.out.println(u3.name + " "+ u3.age+ " "+ u3.city);
		System.out.println(u4.name + " "+ u4.age+ " "+ u4.city);
		System.out.println("-------------");
		
		u1=u2;
		
		System.out.println("u1=u2");
		System.out.println(u1.name + " "+ u1.age+ " "+ u1.city);
		System.out.println(u2.name + " "+ u2.age+ " "+ u2.city);	
		System.out.println(u3.name + " "+ u3.age+ " "+ u3.city);	
		System.out.println(u4.name + " "+ u4.age+ " "+ u4.city);
		System.out.println("-------------");
		
		u2=u3;
		
		System.out.println("u2=u3");
		System.out.println(u1.name + " "+ u1.age+ " "+ u1.city);
		System.out.println(u2.name + " "+ u2.age+ " "+ u2.city);	
		System.out.println(u3.name + " "+ u3.age+ " "+ u3.city);
		System.out.println(u4.name + " "+ u4.age+ " "+ u4.city);
		System.out.println("-------------");
		
		u3=u4;
		
		System.out.println("u3=u4");
		System.out.println(u1.name + " "+ u1.age+ " "+ u1.city);
		System.out.println(u2.name + " "+ u2.age+ " "+ u2.city);	
		System.out.println(u3.name + " "+ u3.age+ " "+ u3.city);	
		System.out.println(u4.name + " "+ u4.age+ " "+ u4.city);
		System.out.println("-------------");
		
		u4=u1;
		
		System.out.println("u4=u1");
		System.out.println(u1.name + " "+ u1.age+ " "+ u1.city);
		System.out.println(u2.name + " "+ u2.age+ " "+ u2.city);	
		System.out.println(u3.name + " "+ u3.age+ " "+ u3.city);
		System.out.println(u4.name + " "+ u4.age+ " "+ u4.city);
				
		
		
		
		
		
	}

}
