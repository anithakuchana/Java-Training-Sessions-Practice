package FunctionsConcepts;

public class Employee {
	
	//functions.method : Same thing
	
	//functions are always written independently; parallel to each other
	//cannot create a function inside a function
	//duplicate functions are not allowed --> called as method overloading
	
	
	//1. no input(parameter) and no return
	
	public void test() {
		System.out.println("Test Method");
	}
	
	public void clickLoginButton() {
		System.out.println("Click on Login button");
	}
	
	
	//2. some input (parameter) and no return
	
	public void add(int a, int b) {
		
		int c= a+b;
		System.out.println(c);
	}
	
	public void login(String username, String password) {
		System.out.println("Enter username: "+ username);
		System.out.println("Enter Password: "+ password);
		
	}
	
	//3. some input(parameters) with return value
	
	
	public int sum(int a, int b) {
		System.out.println("Sum of two integers");
		int z = a+b;
	//	System.out.println(z);
		return z;
		
	}
	
	public boolean isUserActive(String username) {
		if(username.equals("Anitha")) {
			return true;
		}
		else {
			return false;
		}
	}
	
	//4. no input(parameter) with return value
	public String getTrainerName() {
		System.out.print("Get Trainer Name: ");
		return "Anitha";
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e1 = new Employee();
		e1.test();//calling the function
		e1.clickLoginButton();
		e1.add(12,15);
		e1.login("Anitha","Kuchana"); //call by value
		int s1 = e1.sum(10,52);
		System.out.println(s1);
		boolean flag = e1.isUserActive("knitha");
		System.out.println(flag);
		String str= e1.getTrainerName();
		System.out.println(str);
		

	}

}
