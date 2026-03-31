package ExceptionHandling;

import javax.management.RuntimeErrorException;

public class TestData {

	
	
	public static void main(String[] args) {
	
		
		String data = null;
		
		if(data == null){
			throw new RuntimeException("Data Not Found Exception");
		}

		System.out.println("Bye");
	}

}
