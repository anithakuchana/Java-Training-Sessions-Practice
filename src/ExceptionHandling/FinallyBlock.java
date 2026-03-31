package ExceptionHandling;

public class FinallyBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("A");
		try {
			int i = 9/0;
		}
		catch (ArithmeticException e) {
			System.out.println("AE Exception");
			e.printStackTrace();
		}
		finally {
			System.out.println("I am in finally block");
		}
		
		
		
		
		
	}

}
