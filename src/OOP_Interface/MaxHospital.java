package OOP_Interface;

public class MaxHospital extends Medical implements USMedical, IndianMedical{

	
	@Override
	public void Covid() {
		// TODO Auto-generated method stub
		
		System.out.println("WHO --- Covid");
		
	}

	@Override
	public void obgynServices() {
		// TODO Auto-generated method stub
		
		System.out.println("Max -- Obygyn services");
		
	}

	@Override
	public void mentalServices() {
		// TODO Auto-generated method stub
		System.out.println("Max -- Mental services");
		
	}

	@Override
	public void oncologySErvices() {
		// TODO Auto-generated method stub
		System.out.println("Max -- Oncology services");
	}

	@Override
	public void ENTServices() {
		// TODO Auto-generated method stub
		System.out.println("Max -- ENT services");
	}

	@Override
	public void nuroServices() {
		// TODO Auto-generated method stub
		System.out.println("Max -- Nuro services");
	}

	@Override
	public void emergenceyServices() {
		// TODO Auto-generated method stub
		System.out.println("Max -- Emergency services");
	}
	
	
}
