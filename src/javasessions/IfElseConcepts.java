package javasessions;

public class IfElseConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//coment all code : ctrl + forward \
		
		System.out.println(10 == 10); //== Comparision Operator
		
		int i = 10;
		System.out.println(i > 5);
		
		System.out.println(i < 15);
		System.out.println(i>11);
		
		int p = 110;
		int m = 20;
		
		if(m > p) {
			System.out.println("M is greather Than P");
		}
		else {
			System.out.println("M is not greather than p");
		}

		boolean flag = true;
		if(flag) {
			System.out.println("Java");
		}
		else {
			System.out.println("Python");
		}
		
		int marks = 101;
		if(marks >= 90) {
			if(marks >=95) {
				System.out.println("Grade A");
				if(marks == 100) {
					System.out.println("Grade A++");
				}
			}
		}
		else {
			if(marks <=80) {
				System.out.println("Grade B");
			}
			else {
				System.out.println("Bye");
			}
		}
		
		String browser = "Edge";
		
		if(browser.equals("Chrome")){
			System.out.println("Launch Chrome");
		}
		else if(browser.equals("Firefox")) {
			System.out.println("Launch Firefox");
		}
		else if(browser.equals("Edge")) {
			System.out.println("Launch edge");
		}
		else {
			System.out.println("Plz add correct Browser");
		}
			
		
	}

}
