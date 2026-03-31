package MapConcept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//key - value pair
		//Non-Order Based collection
		//HashMap: non-Order Based
		//Linked-HashMap : Order Based/display in provided order
		//Tree Map: Null values are not allowed , Keys will display in the sorted order
		
		
	//	HashMap<String, Integer> empMap = new HashMap<String, Integer>();
	//	LinkedHashMap<String, Integer> empMap = new LinkedHashMap<String, Integer>(); 
	//	TreeMap<String, Integer> empMap = new TreeMap<String, Integer>(); 
		Map<String, Integer> empMap = new HashMap<String, Integer>();
	//	Map<String, Integer> empMap = new LinkedHashMap<String, Integer>();
	//	Map<String, Integer> empMap = new TreeMap<String, Integer>();
		
		empMap.put("Tom",10);
		empMap.put("Anu",20);
		empMap.put("Tim",30);
		empMap.put("Mom",40);
		empMap.put("Mom",50);
	//	empMap.put(null,60);
		
	//	empMap.remove("Anu");
		empMap.replace("Tom",52);
		
		
		System.out.println(empMap.get("Anu"));
		System.out.println(empMap.get("Tim"));
		System.out.println(empMap.get("Mom"));
	//	System.out.println(empMap.get(null));
		
		System.out.println("---------------");
		System.out.println(empMap);
		System.out.println("-----------");
		
		HashMap<String, Object> productMap = new HashMap<String, Object>();
		productMap.put("Name", "Macbook pro");
		productMap.put("Price", 1000);
		productMap.put("stock", "Instock");
		productMap.put("Type", "Laptop");
		
		System.out.println(productMap);
		
	}

}
