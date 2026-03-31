package FunctionsConcepts;

public class Application {
	
	//Method Overloading: with in the same class, when we have multiple methods
	//oop --> poly + morphism --> polymorphism --> Many forms --> compile time polymorphism
	//1. with the same name
	//2. with different number of parameters
	//3. with the different type of parameters
	//4. with the different sequence of the parameters.
	//5. return type coulb be anything - it doesn't matter
	public int test() {
		return 100;
	}
	public void test(int a) {
		
	}
	public void test(int a, int b) {
		
	}
	public void test(int a, String b) {
		
	}
	public void test(String a, int b) {
		
	}
	
	
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Application a1 = new Application();
		a1.test();
		a1.test(10);
		a1.test(12, 10);
		a1.test(23, "ani");
		a1.test("lucky",45);
		
		
		
	}

}
