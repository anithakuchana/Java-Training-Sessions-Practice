package MethodAssignments;

public class MA3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		//Write a program to print the circumference and area of a circle of radius entered by user by defining your own method
		
		
		MA3 a = new MA3();
		a.calculateCircumference(25);
		a.calculateArea(42);
		

	}

	public double calculateCircumference(double radius) {
		double result= 2* Math.PI * radius;
		System.out.println(result);
		return result;
	}
	
	
	public double calculateArea(double radius) {
		double result= 2* radius* radius;
		System.out.println(result);
		return result;
	}
	
}
