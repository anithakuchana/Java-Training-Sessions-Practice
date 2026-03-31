package superpackage;

public class BMW extends Car{
	
	
	public int minSpeed = 200;
	
	public BMW() {
		System.out.println("BMW --- default Constructor");
	}
	
	public BMW(int a) {
		super(100,200);
		System.out.println("BMW ---one parameter default Constructor"+ a);
	}
	public BMW(int a, int b) {
		super(a);
		System.out.println("BMW ---two parameter  Constructor"+ a+b);
	}
	
	@Override
	public void start() {
		System.out.println("BMW --- start");
	}
	

}
