package ExceptionHandling;

public class FInallyBlockInterviewQuestion {
	
	
	public static int getMarks(String name) {
		
		System.out.println("Getting marks :"+ name);
		
		if(name.equals("tom")) {
			System.out.println("Getting the final Marks");
			try {
				int i = 9/0;
				return 100;
				
			}catch(ArithmeticException e) {
				System.out.println("AE is coming");
				return 80;
			}
			finally {
				System.out.println("Finally block...");
				return 70;
			}
		}
		else if(name.equals("peter")) {
			return 90;
		}
		else {
			System.out.println("Invalid student");
			return -1;
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int m1 = getMarks("peter");
		System.out.println(m1);
	}

}
