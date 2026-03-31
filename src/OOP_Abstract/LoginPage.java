package OOP_Abstract;

public class LoginPage extends Page{

	//childclass construtor
	
	public LoginPage() {
		System.out.println("LP --- default constrcutor");
	}
	
	
	@Override
	public void title() {
		// TODO Auto-generated method stub
		System.out.println("Login Page --- Title");
	}

	@Override
	public void url() {
		// TODO Auto-generated method stub
		
		System.out.println(" Login Page --- URL");
	}
	
	@Override
	public void loadingTime() {
		System.out.println("Login ---: 2 sec");
	}
	
	
	public void doLogin() {
		System.out.println("Do login");
	}
	

}
