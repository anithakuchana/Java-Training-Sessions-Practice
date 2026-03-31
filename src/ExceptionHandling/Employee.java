package ExceptionHandling;

public class Employee {
	
	String name;
	
	public static void testing() {
		
		
		System.out.println("A");
		System.out.println("A");
		System.out.println("A");
		
		try {
			int i = 9/0;
			System.out.println("hello");
			
			Employee obj = new Employee();
			obj = null;
			System.out.println(obj.name);
		}
		catch(ArithmeticException e) {
			System.out.println("AE is coming");
			e.printStackTrace();
		}
		catch(NullPointerException e) {
			System.out.println("NPE is coming");
			e.printStackTrace();
		}
		catch(RuntimeException e) {
			System.out.println("Some RunTime is coming");
			e.printStackTrace();
		}
		catch(Exception e) {
			System.out.println("Exception is coming");
			e.printStackTrace();
		}
		catch(Throwable e) {
			System.out.println("Exception is coming");
			e.printStackTrace();
		}
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		testing();
		
		
	}

}
