package javasessions;

public class LogicalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=5;
		int j=20;
		
		if(i>=10 & j>=20) {
			System.out.println("True: Hi");
		}
		else {
			System.out.println("False: Bye");
		}
			
		
		//wap - to find put the highest number (give 3 diff numbers)
		
		int a= 600;
		int b= 500;
		int c= 700;
		int d=4400;
		
		if(a>b && a>c && a>d) {
			System.out.println("A is greatest");
		}
		else if(b>c && b>d) {
			System.out.println("B is the greatest");
		}
		else if(c>d) {
			System.out.println("C is greatest");
		}else
			System.out.println("d is greatest");
		
		

	}

}
