package assignments;

public class DataTypeAssignments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//Write a Java program to add two strings:
		
		String a = "Hello";
		String b = "Naveen K";
		
		System.out.println(a +" "+ b);		
		
//2. Write a Java program to print the sum of two numbers.		
		
		int b1 = 74;
		int b2 = 36;
		
		System.out.println(b1 + b2);
		
//3.  Write a Java program to print the division of two numbers.				
		
		int k1 = 50;
		int k2 = 3;
		System.out.println(k1/k2);
		
		
//4. Write a Java program to compute the specified expressions and print the output. Go to the editor.			
		
		System.out.println((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5));
		
		
//5. 	Try to concat "Hello Selenium" with a character 't'.
		
		System.out.println("Hello Selenium"+"t");
		
//6. Create three int variables having value s like : 100, 200, 3400. Add them and concatenate and generate this output String : "Your Total  amount is. 3700".		
		
		int i = 100;
		int j= 200; 
		int k= 3400;
		
		System.out.println("Your Total Amount is."+ (i+j+k));

//Print the ASCII value of the character 'h'.
		
		char ch= 'h';
		System.out.println(ch+0);
		
		int ascii = ch;
		System.out.println("The ASCII value of " + ch + " is: " + ascii);
		
//Write a program to add 3 to the ASCII value of the character 'd' and print the equivalent character.		
		
		char d = 'd';
		int asci = d;
		int newascii = d+3;
		char newchar = (char)newascii;
		System.out.println(d);
		System.out.println("The ASCII value of " + d + " is: " + asci);
		System.out.println("The Char of " + newascii + " is: " + newchar);

//Write a program to find the square of the number 3.9.	
		
		double num = 3.9;
		double square = num * num;
		
		System.out.println("The Square of "+num+ " is :"+  square);
		
		
	}

}
