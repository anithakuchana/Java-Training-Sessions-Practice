package OOP_Encapsulation;

public class CompanyTest {

	public static void main(String[] args) {
		
		Company c1= new Company("Sarvesh");
		System.out.println(c1.getName());
		System.out.println(c1.getSharePrice());  //will give default value:0.00
		System.out.println(c1.getEmpCount());
		System.out.println(c1.getHq());

	}

}
