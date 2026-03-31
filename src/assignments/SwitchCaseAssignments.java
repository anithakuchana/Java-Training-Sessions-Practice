package assignments;

public class SwitchCaseAssignments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		Find out the greatest number out of four different given numbers:
//		Input the 1st number: 25 
//		Input the 2nd number: 78   
//		Input the 3rd number: 87
//		Input the 4th number: 97
//		Expected Output :
//		The greatest﻿: 97
//			
		//find greatest number
		int a= 25, b=78, c=187, d=97;
		int maxCase;
		if(a>b && a>c && a>d) {
			maxCase =1;
		}
		else if(b>c && b>d) {
			maxCase = 2;
		}
		else if(c>d) {
			maxCase =3;
		}
		else {
			maxCase=4;
		}
		
		switch (maxCase) {
		case 1:
			System.out.println("The Greatest is:" + a);
			break;
		case 2:
			System.out.println("The Greatest is:" + b);
			break;
		case 3:
			System.out.println("The Greatest is:" + c);
			break;
		case 4:
			System.out.println("The Greatest is:" + d);
			break;
		
		}
		
			
//		2. Write a Java program to test a number is positive or negative.
//		Test Data
//		Input number: 35 -- positive number
//		Input number: -11 -- negative number

//       int x = 35, y = -56;
       
       int num1 =35;
       int num2;
       
       if(num1 >=0 ) {
    	   num2 = 1;
       }
       else {
    	   num2 =2;
       }
    	   
       switch (num2) {
       case 1:
		System.out.println("Positive:"+ num1);
		break;

       case 2:
		System.out.println("Negative number:"+ num1);
	}
       
		
	//WAP to check given alphabet character is Vowel or Consonant using Switch - Case
       
       String vowel="o";
       
       switch (vowel) {
	case "a":
		System.out.println("This alphabet is vowel:"+vowel);
		break;
	case "e":
		System.out.println("This alphabet is vowel:"+ vowel);
		break;
	case "i":
		System.out.println("This alphabet is vowel:"+vowel);
		break;
	case "o":
		System.out.println("This alphabet is vowel:"+vowel);
		break;
	case "u":
		System.out.println("This alphabet is vowel:"+vowel);
		break;
	default:
		System.out.println("This alphabet is consonant: "+ vowel);
		break;
	}
		
		
// WAP to run your test cases in a specific environment like: QA, Stage, Dev, UAT, Prod using using Switch - Case		
		
		
		
    String environment="Stage";
       
       switch (environment.toLowerCase()) {
	case "qa":
		System.out.println("Launch environment: "+environment);
		break;
	case "stage":
		System.out.println("Launch environment: "+ environment);
		break;
	case "dev":
		System.out.println("Launch environment: "+environment);
		break;
	case "uat":
		System.out.println("Launch environment: "+environment);
		break;
	case "prod":
		System.out.println("Launch environment: "+environment);
		break;
	default:
		System.out.println("Provide correct environment: "+ environment);
		break;
	}
			
		
//WAP to book the specific type of car from the Uber app using Switch - Case. 
// Car Type: Mini, Sedan, SUV, Premium
// If user passes wrong car type, print please select the right car type	
		
 String carType="Suv";
       
       switch (carType.toLowerCase()) {
	case "mini":
		System.out.println("Uber Car type: "+carType);
		break;
	case "sedan":
		System.out.println("Uber Car type: "+ carType);
		break;
	case "suv":
		System.out.println("Uber Car type: "+carType);
		break;
	case "premium":
		System.out.println("Uber Car type: "+carType);
		break;
	default:
		System.out.println("please select the right Car type "+ carType);
		break;
	}
		

  //WAP to define the interest rate on the basis of Loan type using Switch Case

//Loan Type: Car Loan, Housing Loan, Personal Loan, Education Loan

//for Housing Loan, if user’s salary is less than 35000 USD - print : NOT APPLICABLE FOR Housing Loan     
     
       System.out.println("\n");
       
       
   String loanType="housing loan";
   double salary = 36000;
   double intrestrate;
   
       switch (loanType.toLowerCase()) {
	case "car loan":
		intrestrate = 6.5;
		break;
	case "housing loan":
		
		if(salary <= 35000) {
			System.out.println("NOT APPLICABLE FOR Housing Loan");
			return;
		}
		intrestrate = 8.5;
		break;
	case "personal loan":
		intrestrate =2.3;
		break;
	case "education loan":
		intrestrate =5.6;
		break;
	default:
		System.out.println("Invalid loan type");
        return;
	}
       System.out.println("Interest rate for " + loanType + " is " + intrestrate + "%");
       
       
       
       
       
       
       
       
		
		
		
		
		
	}

}
