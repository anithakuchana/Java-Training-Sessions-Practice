package javasessions;

import java.util.Arrays;

public class ArrayLiteralsConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i[] = { 10, 20, 30, 40, 50 }; // 0-4, li=0, hi=4; l=5

		System.out.println(i.length);
		System.out.println(Arrays.toString(i));
		System.out.println(i[0]);

		i[1] = 15;
		System.out.println(Arrays.toString(i));

		for (int m = 0; m < i.length; m++) {
			System.out.println(i[m] + " ");
		}

		System.out.println("**********\n");
		for (int ele : i) {
			System.out.println(ele);
		}
		System.out.println("**********\n");
		String browser[] = { "Chrome", "Safari", "i.e" };
		for (String ele : browser) {
			System.out.println(ele);
		}
		System.out.println("**********\n");
		Object productInfo[] = { "Macbook", 100, true, 4.80 };

		for (Object ele : productInfo) {
			System.out.println(ele);
		}
		System.out.println("**********");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
