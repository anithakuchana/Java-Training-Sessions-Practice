package assignments;

public class ForLoopAssignments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//. WAP to print following output:
		for (int i=1; i <=5; i++) {
			System.out.println("I am Batman "+i);
		}
	System.out.println("\n");	
//3. WAP to print 10 to 1 using for, while and do-while loop
		for(int j =10; j>=1; j--) {
			System.out.print(j + ", ");
		}
	System.out.println("\n");	
	
//Write a program in Java to print all the multiplication of 5 from 1 to 100 using while /for/do-while loop
	
	for(int k=1; k<=100; k++) {
		if(k%5 ==0) {
			System.out.print(k + ", ");
		}
	}
	
//Print all odd and even numbers between 1 to 100
	System.out.println("\n\nEven Numbers\n");
	for(int a=1; a<=100; a++) {
		if(a%2 ==0) {
			System.out.print(a + ", ");
		}
	}
	System.out.println("\n\nOdd Numbers\n");
	for(int a=1; a<=100; a++) {
		if(a%2 !=0) {
			System.out.print(a + ", ");
		}
	}
//Print A-Z , a-z, 0-9 with  the respective ASCII numbers the console one using while and for loop.
	
	System.out.println("\n");
	
	for(char ch='a'; ch<='z';ch++) {
		System.out.print(ch + ":"+(byte)ch+ ", ");
	}
	System.out.println("\n");
	
	for(char ch='A'; ch<='Z';ch++) {
		System.out.print(ch + ":"+(byte)ch+ ", ");
	}
	System.out.println("\n");
	
	for(char ch='0'; ch<='9';ch++) {
		System.out.print(ch + ":"+(byte)ch+ ", ");
	}
	
	
//9. Print the following series: 

//1.0 2.0 3.0  ...... 10.0  
	
	System.out.println("\n");
	for(double d=1; d<=9; d++) {
		System.out.print(d + ", ");
	}
	


//0 9 18 27 36 …99	
	System.out.println("\n");
	for(int i=0; i<=100; i++) {
		if(i%9 ==0) {
			System.out.print(i + ", ");
		}
	}
	
	
//Print only vowels (aeiou) using for and while loop. Start the loop from ‘a‘ to ‘z‘.
	
	System.out.println("\n\n Vowel\n");
	for(char ch='a';ch<='z'; ch++) {
		if(ch =='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u') {
			System.out.print(ch + ", ");
		}
	}
	System.out.println("\n\n Consonant\n");
	for(char ch='a';ch<='z'; ch++) {
		if(ch !='a'&& ch!='e'&& ch!='i'&& ch!='o'&& ch!='u') {
			System.out.print(ch + " ");
		}
	}
	
//Print 1 to 10 and break the loop once you find the multiplication of 7 with a message "bye, see you tomorrow".
	System.out.println("\n");
	for(int i =1; i <=10; i++) {
		
		if(i%7==0) {
			System.out.println("bye, see you tomorrow");
			break;
		}
		System.out.print(i + " ");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
	}

}
