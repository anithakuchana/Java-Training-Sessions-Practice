package assignments;

public class IFElseAssignments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Find out the greatest number out of four different given numbers:
//			Input the 1st number: 25 
//			Input the 2nd number: 78   
//			Input the 3rd number: 87
//			Input the 4th number: 97
//			Expected Output :
//			The greatest﻿: 97
//		
		
		int a= 25, b=78, c=187, d=97;
		if(a>b && a>c && a>d) {
			System.out.println("The Greatest :" + a);
		}
		else if(b>c && b>d) {
			System.out.println("The Greatest :" + b);
		}
		else if(c>d) {
			System.out.println("The Greatest :" + c);
		}
		else {
			System.out.println("The Greatest :" + d);
		}
			
	
//		2. Write a Java program to test a number is positive or negative.
//		Test Data
//		Input number: 35 -- positive number
//		Input number: -11 -- negative number

//       int x = 35, y = -56;
		
		
		 int num1 =-35;
	       
	       if(num1 >=0 ) {
	    	   System.out.println("Positive");
	       }
	       else if(num1 <0){
	    	   System.out.println("Negative");
	       }
		
	       int x = -5;
	       int y = -8;
	       
	       if(x>0) {
	    	   if(y>0) {
	    		   System.out.println("x is Positive number");
	    	   }
	    	   else {
	    		   System.out.println("x is positive and y is Negative NUmber");
	    	   }
	    	   
	       }else {
	    	   System.out.println("X is not POsitive number");
	       }
	       
	       
	       
	//WAP to check number is odd or even using If - Else
	       
	       int number =4;
	       
	       if(number%2 ==0) {
	    	   System.out.println(" Even Number:"+number);
	       }
	       else {
	    	   System.out.println("odd number: "+ number);
	       }
	       

	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
	       
		
	}

}
