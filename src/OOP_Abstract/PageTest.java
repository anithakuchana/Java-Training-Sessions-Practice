package OOP_Abstract;

public class PageTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LoginPage lp = new LoginPage();
		lp.title();
		lp.loadingTime();
		lp.url();
		Page.logo();
		lp.doLogin();
		
		System.out.println("--------------------------");
		//Top Casting: Child class object can be referred by abstract parent class ref variable
		
		Page p = new LoginPage();
		p.loadingTime();
		p.title();
		p.url();
		

	}

}
