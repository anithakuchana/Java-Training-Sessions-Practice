package OOP_Interface;

public class TestHospital {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FortisHospital fh = new FortisHospital();
		fh.cardioServices();
		fh.ENTServices();
		fh.medicalTraining();
		fh.mentalServices();
		fh.nuroServices();
		fh.obgynServices();
		fh.oncologySErvices();
		fh.OPTServices();
		fh.pediaServices();
		fh.physioServices();
		fh.ER();
		fh.treatment();
		System.out.println(USMedical.min_fee);
		System.out.println(FortisHospital.min_fee);
		
		USMedical.usMedicalBilling();
		fh.training();
		fh.Covid();
				
		
		System.out.println("-------------------------\n");
		
		//Top Casting: child class object can be referred by parent interface ref variable
		
		
		UKMedical uk = new FortisHospital();
		uk.cardioServices();
		uk.pediaServices();
		uk.physioServices();
		
		
		System.out.println("-------------------------\n");
		
		USMedical us = new FortisHospital();
		us.ENTServices();
		us.nuroServices();
		us.training();
		us.Covid();
		
		System.out.println("-------------------------\n");
		
		IndianMedical in = new FortisHospital();
		in.mentalServices();
		in.obgynServices();
		in.oncologySErvices();
		in.Covid();
		
		System.out.println("-------------------------\n");
		
		
		
	}

}
