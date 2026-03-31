package DynamicArray;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//ArrayList -- default class in java
		
		ArrayList ar = new ArrayList();
		ar.add(100);
		ar.add(200);
		ar.add(300);
		
		System.out.println(ar.size());
		System.out.println(ar);
		
		ar.add(400);
		ar.add(500);
		
		System.out.println(ar.size());
		System.out.println(ar.get(1));
	//	System.out.println(ar.get(6));//Index Out of Bound
		
		ar.add(1, 150);
		System.out.println(ar);
		
		ar.set(2, 250); //replace/update the value
		System.out.println(ar);

		System.out.println(ar.getFirst());
		
		ar.remove(0);
		System.out.println(ar);
		System.out.println(ar.reversed());
		ar.add(1,542);
		System.out.println(ar);
		
		System.out.println("------------------");
		
//		ArrayList ar1 = new ArrayList(20);
//		ar1.add(2, 100); //IOB
//		System.out.println(ar1.get(0));
		
		
	}

}
