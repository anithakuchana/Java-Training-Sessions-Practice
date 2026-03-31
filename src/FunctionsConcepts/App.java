package FunctionsConcepts;

public class App {
	
	public void m1() {
		System.out.println("M1 method");
		m2();
	}
	
	public void m2() {
		System.out.println("M2 method");
		m3();
	}
	
	public void m3() {
		System.out.println("M3 method");
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		App a1 = new App();
		a1.m1();
		
	}

}
