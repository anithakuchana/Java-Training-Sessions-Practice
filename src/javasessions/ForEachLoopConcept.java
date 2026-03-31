package javasessions;

public class ForEachLoopConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(" ****** Int For Each Loop******");

		int m[] = new int[4];
		m[0] = 20;
		m[1] = 21;
		m[2] = 52;
		m[3] = 85;

		for (int e : m) {
			System.out.println(e);
		}

		System.out.println(" ****** Float For Each Loop******");

		float marks[] = new float[5]; // 0-4; li=0; hi=4; l=5;

		marks[0] = 12.33f;
		marks[1] = 52.39f;
		marks[2] = 45.63f;
		marks[4] = 100;
		for (float ele : marks) {
			System.out.println(ele);
		}

		System.out.println("\n ****** Char For Each Loop******\n");
		char name[] = new char[5]; // 0-3; li=0; hi=3; l=4;

		name[0] = 'v';
		name[1] = 'a';
		name[4] = 'r';
		name[2] = '0';

		for (char ele : name) {
			System.out.print(ele + ":" + (byte) ele + " ");

		}

		System.out.println("\n\n ****** String For Each Loop******");

		String browser[] = new String[4]; // 0-3; li=0;hi=3;l=4;

		browser[0] = "Chrome";
		browser[1] = "firefox";
		browser[2] = "edge";

		for (String ele : browser) {
			System.out.println(ele);
		}

		System.out.println("\n\n ****** Reverse Order ******");

		int num[] = new int[4];
		num[0] = 20;
		num[1] = 21;
		num[2] = 52;
		num[3] = 85;

		for (int i = 3; i >= 0; i--) {
			System.out.println(num[i]);
		}
		System.out.println("\n ****** Reverse Order using for each******");
		// Reverse order using for each loop

		int count = num.length - 1;
		for (int ele : num) {
			System.out.println(num[count]);
			count--;
		}

		
		System.out.println("\n\n ****** String For Loop******");

		String empData[] = new String[4]; // 0-3; li=0;hi=3;l=4;

		empData[0] = "lucky";
		empData[1] = "Anitha";
		empData[2] = "Amu";
		empData[3] = "AAru";
		
		for(int i=0; i<=empData.length-1; i++) {
			//System.out.println(empData[i]);
			
			if(empData[i].equals("Amu")) {
				System.out.println(empData[i] + " Salary is increased by 10%");
			}
			else {
				System.out.println(empData[i]+ " Salary is increased by 5%");
			}
		}
		
		System.out.println("\n****** String Foreach  Loop******\n");	
		for(String ele:empData) {
			if(ele.equals("Amu")) {
				System.out.println(ele + " Salary is increased by 10%");
			}
			else {
				System.out.println(ele+ " Salary is increased by 5%");
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
