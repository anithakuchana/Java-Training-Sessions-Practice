package OOP_Interface;

public class FortisHospital extends Medical implements UKMedical,USMedical,IndianMedical{

	@Override
	public void pediaServices() {
		// TODO Auto-generated method stub
		
		System.out.println("Fortis Hospital -- UK Medical -- Pedia Services");
	}

	@Override
	public void cardioServices() {
		// TODO Auto-generated method stub
		
		System.out.println("Fortis Hospital -- UK Medical -- Cardio Services");
		
	}

	@Override
	public void physioServices() {
		// TODO Auto-generated method stub
		
		System.out.println("Fortis Hospital -- UK Medical -- Physio Services");
		
	}

	@Override
	public void ENTServices() {
		// TODO Auto-generated method stub
		System.out.println("Fortis Hospital -- US Medical -- ENT Services");
	}

	@Override
	public void nuroServices() {
		// TODO Auto-generated method stub
		System.out.println("Fortis Hospital -- US Medical -- Nuro Services");
	}

	@Override
	public void obgynServices() {
		// TODO Auto-generated method stub
		System.out.println("Fortis Hospital -- Indian Medical -- OB-GYN Services");
	}

	@Override
	public void mentalServices() {
		// TODO Auto-generated method stub
		System.out.println("Fortis Hospital -- Indian Medical -- Mental Health Services");
	}

	@Override
	public void oncologySErvices() {
		// TODO Auto-generated method stub
		System.out.println("Fortis Hospital -- Indian Medical -- Oncology Services");
	}
	
	
	//individual Methods
	
	public void medicalTraining() {
		System.out.println("FH -- medical Training");
	}
	
	public void OPTServices() {
		System.out.println("FH -- Opt SErvices");
	}

	@Override
	public void emergenceyServices() {
		// TODO Auto-generated method stub
		
		System.out.println("Call - 911; call 108");
		
	}
	
	//default ---> public
	@Override
	public void training() {
		System.out.println("FH -- medical training");
	}

	@Override
	public void Covid() {
		// TODO Auto-generated method stub
		System.out.println("Who - US Covid");
	}
	

}
