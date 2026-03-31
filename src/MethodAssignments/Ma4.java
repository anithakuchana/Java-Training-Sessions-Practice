package MethodAssignments;

public class Ma4 {

	//Define two methods to print the maximum and the minimum number respectively among three numbers
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ma4 m1 = new Ma4();
		m1.findMinNumber(15, 24, 22);
		m1.findMaxNumber(45,55, 14);
		
	}

	
	public void findMinNumber(int a, int b, int c) {
		
		if(a <b && a< c) {
			System.out.println("Minimum number is a: "+ a);
		}
		else if(b<c){
			System.out.println("Minimum number is b :"+ b);
			
		}
		else {
			System.out.println("Minimum number is c :"+ c);
		}
	}
	
	
public void findMaxNumber(int a, int b, int c) {
		
		if(a >b && a> c) {
			System.out.println("Max number is a: "+ a);
		}
		else if(b>c){
			System.out.println("Maximum number is b :"+ b);
			
		}
		else {
			System.out.println("Maximum number is c :"+ c);
		}
	}
	
	
}
