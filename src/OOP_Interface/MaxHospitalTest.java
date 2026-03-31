package OOP_Interface;

public class MaxHospitalTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MaxHospital mx= new MaxHospital();
		mx.Covid();
		mx.emergenceyServices();
		mx.ENTServices();
		mx.ER();
		mx.mentalServices();
		mx.nuroServices();
		mx.obgynServices();
		mx.oncologySErvices();
		mx.training();
		mx.treatment();
		System.out.println(mx.min_fee);
		
		
		USMedical us = new MaxHospital();
		us.Covid();
		us.emergenceyServices();
		us.ENTServices();
		us.nuroServices();
		us.training();
		
		
		
		

	}

}
