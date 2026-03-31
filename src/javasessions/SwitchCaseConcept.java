package javasessions;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String browser = "opera";
		
		switch (browser.toLowerCase()) {
		case "chrome":
			System.out.println("Launch Chrome");
			break;
		case "firefox":
			System.out.println("Launch firefox");
			break;
		case "ie":
			System.out.println("Launch ie");
			break;
		case "safari":
			System.out.println("Launch safari");
			break;
		case "edge":
			System.out.println("Launch edge");
			break;
		default:
			System.out.println("Please provide the correct browser");
			break;
		}
		System.out.println("Enter the URL");
		
	
	
	
	//1 - 100
			//byte, short, int, String -- allowed
			//long, float, double, boolean -- is not allowed
			int marks = 90;
			
			switch (marks) {
			case 90:
				System.out.println("grade A");
				break;
			case 50:
				System.out.println("grade B");
				break;
			case 100:
				System.out.println("grade A++");
				break;
			case 0:
				System.out.println("FAILED");
				break;

			default:
				System.out.println("invalid marks");
				break;
			}
			
			
			//boolean in switch case: not allowed
			
//			boolean flag = true;
//			
//			switch (flag) {
//			case true:
//				
//				break;
//			case false:
//				
//				break;
	//
//			default:
//				break;
//			}
			
			
			//char: numeric:
			char ch = 't';
			
			switch (ch) {
			case 'a':
				System.out.println("a is vowel");
				break;
			case 'e':
				System.out.println("e is vowel");
				break;
			case 'i':
				System.out.println("i is vowel");
				break;
			case 'o':
				System.out.println("o is vowel");
				break;
			case 'u':
				System.out.println("u is vowel");
				break;

			default:
				System.out.println(ch + " is a consonant");
				break;
			}
			
			
			
			char th = 'B';
			
			switch (th) {
			case 65:
				System.out.println("hiii");
				break;
			case 'B':
				System.out.println("hello");
				break;

			default:
				System.out.println("BYE");
				break;
			}
			
			//use cases of switch case:
			//1. cross browser testing: ch/ff/edge/safari
			//2. cross OS/Platform: windows/mac/linux
			//3. multi env testing: qa/dev/stage/uat/prod
			//4. devices: ios/andorid/windows/desktop/browser
			//5. uber app: type of car: mini/sedan/suv/
			//6. RABC: users: admin/customer/seller/cat manager/vendor/delivery
			//7. payment methods: upi/paypal/cc/emi
			//8. api automation: GET/POST/PUT/DELETE
			

	}
}
