package assignments;

public class FactorialConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 6;
		
		long fact = 1;
		
		for(int i= 1; i<=number ; i++ ) {
			
			fact = fact * i;
			
			
		}
		
		System.out.println("Factoral of "+ number + "is :"+ fact);
		
		System.out.println("------------- using with Recurssion method ------------");
		
		int num = 6;
		long result = getfactorialWithRecursion(num);
		
		System.out.println("Factorial using with recursion :"+ result);
		
		
	}
	
	
	public static long getfactorialWithRecursion(int num) {
		
		if(num == 0 || num ==1) {
			return 1;
		}
		return num * getfactorialWithRecursion(num -1); 
	}

}
