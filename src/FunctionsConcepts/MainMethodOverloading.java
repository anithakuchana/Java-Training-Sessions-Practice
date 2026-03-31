package FunctionsConcepts;

public class MainMethodOverloading {
	
	public static void main(int a) {
		// TODO Auto-generated method stub
		
		System.out.println("Main Method: "+ a);

	}

	
	
	public static void main(int a, int b) {
		// TODO Auto-generated method stub
		System.out.println("Main Method: "+ (a+b));

	}
	
	public static void main(String[] a) {
		// TODO Auto-generated method stub
		System.out.println("Main Method");
//		System.out.println(a[0]);//AIOB
		
		MainMethodOverloading.main(10);
		MainMethodOverloading.main(12,15);
		
		
	}
	

	

}
