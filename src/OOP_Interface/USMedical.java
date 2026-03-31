package OOP_Interface;

public interface USMedical extends WHO {

	int min_fee = 10;
	//interfaces cars are static and final in nature by default
	//access them using interface name
	
	public void ENTServices();
	
	public void nuroServices();
	
	public void emergenceyServices();
	
	//static method with the method body
	public static void usMedicalBilling() {
		System.out.println("US Medical Billing");
	}
	
	
	//2. default method with the method body(Non-Static)
	//default keyword is only for interfaces
	
	default void training() {
		System.out.println("Us medical training");
	}
	
	
}
