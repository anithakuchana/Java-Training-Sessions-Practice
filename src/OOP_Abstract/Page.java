package OOP_Abstract;

public abstract class Page {

	//can be written abstract and non-abstract classes
	//cannot create the object for an abstract class
	//Can we create the const.. of the constructor class : Yes
	//abstract constuctor will be called when you create the object of the child class
	
	public Page() {
		System.out.println("Parent---Page default constructor");
	}
	
	public Page(int a) {
		System.out.println("Page default constructor"+ a);
	}
	
	public Page(int a,int b) {
		System.out.println("Page default constructor"+ a + b);
	}
	
	
	
	
	
	public abstract void title();
	
	public abstract void url();
	
	
	//non-abstract methods
	
	public void loadingTime() {
		System.out.println("Page --- loading Time: 10 sec");
	}
	
	public static final void logo() {
		System.out.println("Page --- logo");
	}
	
}
