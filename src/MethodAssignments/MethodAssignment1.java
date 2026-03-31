package MethodAssignments;

public class MethodAssignment1 {

	
	//1.Write a program to print the addition/subtraction/division/multiplication of two numbers entered by user by defining your own method
	
	  	
	
		public static void main(String[] args) {
		// TODO Auto-generated method stub
			
			MethodAssignment1 a = new MethodAssignment1();
			a.addition(25,36);
			a.sub(25,36);
			a.division(25,5);
			a.multiplication(12,14);
			a.product(25.36,54.36);

	}
		
	public int addition(int a, int b) {
		int c= a+b;
		System.out.println("Additiona:"+c);
		return c;
	}
		
	public int sub(int a, int b) {
		int c= a-b;
		System.out.println("Subtraction: "+c);
		return c;
	}
	public int multiplication(int a, int b) {
		int c= a * b;
		System.out.println("Multiplication :"+c);
		return c;
	}
		
	public int division(int a, int b) {
		int c= a * b;
		System.out.println("Division :"+c);
		return c;
	}
	
	public double product(double a, double b) {
		double c = a*b;
		System.out.println("Double c :"+ c);
		return c;
	}

}
