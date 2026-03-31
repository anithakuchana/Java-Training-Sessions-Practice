package FunctionsConcepts;

public class Testing {
	
	
	public void getMail() {
		System.out.println("Get Mail...");
	}
	
	public static void sendMail() {
		System.out.println("Sending mails...");
	}
	
	
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//how to call non-static function: create an object
		Testing t1 = new Testing();
		t1.getMail();
		
		//how to call Static function:
		//1. using the class name
		Testing.sendMail();
		
		//2. call it directly
		sendMail();
		
		//3. using the object ref name
	//	t1.sendMail();
		
	}

}
