package classobjectsessions;

public class Employee {
	
	String name;
	int age;
	String empId;
	String deptName;
	char gender;
	boolean isPermanent;
	double salary;
	
	
	
	
	public static void main(String[] args) {
		
		//class : category, blueprint -- fields/class variables/instance vars
		//object/instances: Physical entity - properties
		//non primitive - no fixed memory
		
		//create object inside the method : using new keyword
		
		Employee e1 = new Employee();  //new Employee() is the object, e1: object name/Reference, 
		e1.name = "Anitha";
		e1.age = 45;
		e1.empId = "e142536";
		e1.deptName = "QA";
		e1.isPermanent = true;
		e1.salary = 45236.52;
		e1.gender = 'f';
		
		System.out.println(e1.name);
		System.out.println(e1.age);
		System.out.println(e1.empId);
		System.out.println(e1.deptName);
		System.out.println(e1.gender);
		System.out.println(e1.isPermanent);
		System.out.println(e1.salary);
		
		// null reference object 
		Employee e3 = new Employee();
		e3 = null;
		e3.name = "Anu"; // Null POinter Exception
		System.out.println(e3.name);
		
		//no reference objects

		
		
		
		
		
		
		
		
	}
	
	

}
