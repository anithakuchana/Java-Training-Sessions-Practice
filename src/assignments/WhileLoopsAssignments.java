package assignments;

public class WhileLoopsAssignments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//WAP to print following output:
		
		int i = 1;
		while(i<=5) {
			System.out.println("I am Batman﻿");
			i++;
			
		}
		int i1 = 1;
		while(i1<10) {
			System.out.println("I am Batman﻿ " +i1);
			i1++;
			
		}
		
//WAP to print 10 to 1 using for, while and do-while loop
		System.out.println("\n");
		
		int j =10;
		while(j >= 1) {
			System.out.print(j + ", ");
			j--;
		}
		
//4. Write a program in Java to print "Hello World" ten times using while loop
		
		System.out.println("\n");
		
		int x = 1;
		while(x<=10) {
			System.out.println("Hello World ");
			x++;
		
		}
		
		System.out.println("\n");
		
//Write a program in Java to print all the multiplication of 5 from 1 to 100 using while /for/do-while loop		
		
		int a =1;
		while (a <=100) {
			if( a %5 ==0) {
				System.out.print(a + ", ");
			}
			a++;
		}
		
		System.out.println("\n");
		
//Print all odd and even numbers between 1 to 100
		
		int y = 1;
		
		System.out.println("Even Numbers");
		while(y <=100) {
			if(y %2 ==0) {
				System.out.print(y + ", ");
		}
			y++;
			
	}

		System.out.println("\n");
		System.out.println("odd Numbers");
		int y1 = 1;
		while(y1 <=100) {
			if(y1 %2 !=0) {
				System.out.print(y1 + ", ");
		}y1++;
			
	}
			
//	Print A-Z , a-z, 0-9 with  the respective ASCII numbers the console one using while
	System.out.println("\n");
	 char ch = 'a';
	 while(ch <='z') {
		 System.out.print( ch + ":"+ (byte)ch + ", ");
		 ch++;
	 }
	 
	 System.out.println("\n");
	 char ch1 = 'A';
	 while(ch1 <='z') {
		 System.out.print( ch1 + ":"+ (byte)ch1 + ", ");
		 ch1++;
	 }
		
	 System.out.println("\n");
	 char ch2 = '0';
	 while(ch2 <='9') {
		 System.out.print( ch2 + ":"+ (byte)ch2 + ", ");
		 ch2++;
	 }
		
	 
	 
//9. Print the following series: 

//1.0 2.0 3.0  ...... 10.0  


	 System.out.println("\n");
	 double d = 1.0;
	 while(d <=10.0) {
		 System.out.print(d + " ");
		 d++;
	 }
	 
//0 9 18 27 36 …99	 
	 
	 
	 System.out.println("\n");
	 int z = 0;
	 while(z <=100) {
		 if( z%9 ==0) {
			 System.out.print(z + ", ");
		 }z++;
	 }
	 
	 
// Print only vowels (aeiou) using for and while loop. Start the loop from ‘a‘ to ‘z‘.
	 
	 System.out.println("\n");
	 
	 
	 char vow = 'a';
	 System.out.println("Vowel");
	 while(vow <='z') {
		 if(vow == 'a'|| vow =='e' || vow =='i'|| vow =='o'|| vow=='u') {
			System.out.print(vow + ", "); 
			
		 }
		 vow++;
	 }
	 
 System.out.println("\n");
	 
	 
	 char con = 'a';
	 System.out.println("Consonant");
	 while(con <='z') {
		 if(con != 'a'&& con !='e' && con !='i' && con !='o'&& con!='u') {
			System.out.print(con + ", "); 
			
		 }
		 con++;
	
	 }	 
	 
//Print 1 to 10 and break the loop once you find the multiplication of 7 with a message "bye, see you tomorrow".	 
	 System.out.println("\n");
	 int e = 1;
	 while(e <=10) {
		 System.out.println(e);
		 
		 if(e%7 ==0) {
			
			 System.out.println("bye, see you tomorrow");
			 break;
	 } e++;
		
		
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 

}
}