package javasessions;

import java.util.Arrays;

public class ArrayTwoDim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num[][] = new int[4][4];
		
		num[0][0] = 10;
		num[0][1] = 20;
		num[0][2] = 30;
		num[0][3] = 40;
		num[1][0] = 15;
		num[1][1] = 25;
		num[1][2] = 35;
		num[1][3] = 45;
		
		System.out.println(num); //memory address of array
		
		System.out.println(Arrays.deepToString(num));
		
		System.out.println(num.length); //total number of rows
	
		//2d Array Literals
		
		int numbers[][]= {
				{10,20,30,40},
				{15,25,35,45},
				{50,60,70,80},
				
				
		};
		System.out.println(Arrays.deepToString(numbers));
		System.out.println("--------------");
		
		for(int i=0;i<numbers.length;i++) {
			for(int j=0;j<numbers[i].length;j++) {
				System.out.print(numbers[i][j] + " ");
				
			}
			System.out.println("");
		}
		
		System.out.println("---For Each Loops-----------\n");
		
		for(int row[]:numbers) {
			for(int col: row) {
				System.out.print(col + " ");
			}
			System.out.println();
		}
		
		System.out.println("---For Each Loops-----------\n");
		
		
		
		Object userData[][]= {
				{"Anu1", "Kuchana1", "442-885-8456", "anu1@gmail.com", "as1@123", "as1@123"},
				{"Anu2", "Kuchana2", "442-885-8457", "anu2@gmail.com", "as2@123", "as2@123"},
				{"Anu3", "Kuchana3", "442-885-8458", "anu3@gmail.com", "as3@123", "as3@123"},
		};
		
		System.out.println(Arrays.deepToString(userData));
		System.out.println();
		for(Object row[]:userData) {
			for(Object col:row) {
				System.out.print(col + " ");
		}
		System.out.println();
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

	}
