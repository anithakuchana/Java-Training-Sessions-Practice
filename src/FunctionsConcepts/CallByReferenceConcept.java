package FunctionsConcepts;

public class CallByReferenceConcept {
	
	public void pop() {
		System.out.println("non-Static pop-method");
		
		//NS--> S ( Non Sttic method --> Static Method)
		
		//CallByReferenceConcept.top();
		
	}
	
	public static void top(CallByReferenceConcept obj1) {
		System.out.println("Static top-method");
		
		//S --> NS
		obj1.rest();
		obj1.pop();
		
		
	}
	
	public void rest() {
		System.out.println("non-Static rest-method");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CallByReferenceConcept obj = new CallByReferenceConcept();
		//obj.pop();
		
		//S --> S 
		
		CallByReferenceConcept.top(obj);
		
		
		
	}

}
