package javasessions;

public class DecrementConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("***** Post - Decrement Concepts ******");
		
		int a = 2;
		int b = a--;
		
		System.out.println(a);
		System.out.println(b);
		
		int c = -89;
		int d = c--;
		
		System.out.println(c); // -90
		System.out.println(d); //-89
		
		int totalAmount = 500;
		
		System.out.println(totalAmount--); //500
		System.out.println(totalAmount); //499
	
		System.out.println("***** Pre - Decrement Concepts ******");
		
		int v = 2;
		int v1 = --v;
		System.out.println(v); // -2+1 = 1
		System.out.println(v1); //2-1 = 1

		int billing = -9000;
		System.out.println( --billing); //-9000-1 = -9001
		System.out.println(billing); //-9001
				
				
				
		
		
	}

}
