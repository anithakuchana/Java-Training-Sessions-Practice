package DynamicArray;

import java.util.ArrayList;

public class ArrayListGenerics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> empList = new ArrayList(); // default virtualCapacity is 10

		empList.add("Tom");
		empList.add("Vijay");
		empList.add("Peter");
		empList.add("Ravi");
		empList.add("Anu");
		empList.add("Pooja");
		empList.add("Lucky");

		System.out.println(empList.size());
		System.out.println(empList);

		// Iterate arraylist: using for loop/ index based and foreach loop
		System.out.println("\n----- for loop ----------\n");

		for (int i = 0; i < empList.size() - 1; i++) {

			System.out.println(empList.get(i));
		}

		System.out.println("\n----- for each loop ----------\n");

		for (String e : empList) {
			System.out.println(e);

		}

		System.out.println("\n----- lambda expression loop ----------\n");
		empList.forEach(e -> System.out.println(e));
		
		System.out.println("\n----- ----------\n");
		
		ArrayList<Integer> marksList = new ArrayList();
		marksList.add(200);
		marksList.add(100);
		
		marksList.forEach(e-> System.out.println(e));
		System.out.println("\n----- lambda expression loop ----------\n");
		
		ArrayList<Double> salaryList = new ArrayList();
		salaryList.add(5236.20);
		salaryList.add(4523.63);
		
		salaryList.forEach(e -> System.out.println(e));
		
		System.out.println("\n----- lambda expression loop ----------\n");
		
		ArrayList<Object> empDataList = new ArrayList();
		empDataList.add("Anitha");
		empDataList.add(4523.63);
		empDataList.add(30);
		empDataList.add(true);
		empDataList.add('F');
		
		empDataList.forEach(e -> System.out.println(e));
		

	}

}
