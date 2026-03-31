package FunctionsConcepts;

import java.util.Arrays;

public class Customer {

	// WAF: to get the cart details with all products
	// name: getCarDetails(String customerName)
	// return: String[] --> array of products

	public String[] getCartDetails(String customerName) {
		System.out.println("Gettting the cart details ...." + customerName);

		if (customerName.equals("Snehal")) {

			String product[] = { "macbook pro", "nike t shirt", "iphone", "ipad" };
			return product;
		} else if (customerName.equals("Anitha")) {

			String product[] = { "macbook pro17 ", "nike t shirt", "iphone 17 pro" };
			return product;
		} else if (customerName.equals("Lucky")) {

			String product[] = { "chromebook", "nike shoes", "samsung" };
			return product;
		} else {
			System.out.println("Customer is not found ..." + customerName);
			return null;
		}

	}
	// Homework Switch Case
	

	public String[] getCartsDetails(String customerName) {
		System.out.println("Gettting the cart details ...." + customerName);
		
//		String s[] = { "macbook pro", "nike t shirt", "iphone", "ipad" };
//		String s1[]= { "macbook pro17 ", "nike t shirt", "iphone 17 pro" };
//		String s2[]= { "chromebook", "nike shoes", "samsung" };
//		String s3[]= null;
		
		switch (customerName.trim().toLowerCase()){
		case "anitha":
			String s[] = { "macbook pro", "nike t shirt", "iphone", "ipad" };
			return s;
		case "lucky":
			String s1[]= { "macbook pro17 ", "nike t shirt", "iphone 17 pro","airpods" };
			return s1;
		case "amu":
			String s2[]= { "chromebook", "nike shoes", "samsung" };
			return s2;
		default:
			System.out.println("Customer is not found ..." + customerName);
			return null;
			
			
		}
		

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Customer c1 = new Customer();
		String result[] = c1.getCartDetails("Lucky");
		System.out.println(Arrays.toString(result));
		System.out.println("Cart size for the customer :" + result.length);
		
		System.out.println("-----------------------");
		String r[]= c1.getCartsDetails("Lucky");
		System.out.println(Arrays.toString(r));
		System.out.println("Cart size for customers..:"+ r.length);

	}

}
