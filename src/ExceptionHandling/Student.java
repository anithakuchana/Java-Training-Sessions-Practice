package ExceptionHandling;

public class Student {
	
	
	public static void t1() {
		System.out.println("T1 method");
		t2();
	}
	
	public static void t2() {
		System.out.println("T2 method");
		try {
		  t3();
		}
		catch(ArithmeticException e) {
			System.out.println("AE is coming");
			e.printStackTrace();
		}
	}
	
	public static void t3() throws ArithmeticException {
		System.out.println("T3 method");
		int i = 9/0;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          t1();
          
          System.out.println("Bye");
	}

}
