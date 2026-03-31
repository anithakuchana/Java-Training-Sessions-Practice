package javasessions;

import java.util.Arrays;

public class ArrayLimitationsConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		//limitaions/Disadvantages of array
//		1. Size is fixed for Array (Static Array) ==> to overcome this proble to use dynamic arrays[ArrayList]
//		2.Similar type of data: to overcome this, we need to use Object Static array or ArrayList --> Homogenius
//		3.
		
		//default value of non-primitive values is : null
		
		//emp info:name(String), age(int),Salary(double), gender(char), isPermanant(boolean)
		
		Object empInfo[] = new Object[5];
		System.out.println(Arrays.toString(empInfo));
		
		empInfo[0] = "Anu";
		empInfo[1] = 35;
		empInfo[2] = 34.89;
		empInfo[3] ='f';
		empInfo[4] = true;
		empInfo[2] =40.58;
		
		
		System.out.println(Arrays.toString(empInfo));
		
		for(Object ele: empInfo) {
			System.out.println(ele);
		}
		
		System.out.println("____________");
		for(int i=0; i<empInfo.length; i++) {
			System.out.println(empInfo[i]);
		}
		
	

	}

}
