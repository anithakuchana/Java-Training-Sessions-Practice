package FunctionsConcepts;

public class User {

	
	//AC: Getting the student marks
	//WAF: function Name: Get studentMarks(String studentName)
	//1 parameter: studentName(String)
	//return: Marks(int)
	
	public int getStudentMarks(String studentName) {
		
		System.out.println("getting the marks for: " + studentName);
		
		if(studentName.equals("Anitha")) {
			return 90;
		}
		else if(studentName.equals("Lucky")) {
			return 80;
		}
		else if(studentName.equals("Amrutha")) {
			return 75;
		}
		else if(studentName.equals("Aaradhya")) {
			return 70;
		}
		else 
			System.out.println("Student not found");
			return 0;
		
		
	}
	
	
	public int getMarks1(String studentName) {
		System.out.println("getting the marks for: " + studentName);
		
		switch (studentName.trim().toLowerCase()) {
		case "snehal":
			return 90;
		case "anitha":
			return 85;
		case "vijay":
			return 80;
		case "lucky":
			return 75;
		case "naveen":
			return 70;

		default:
			System.out.println("Student is not found .... "+ studentName);
			return 0;

		}

	}
	
	
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User usr = new User();
		int m1 = usr.getStudentMarks("Anitha");
		System.out.println(m1);
		
		if(m1 >=1 && m1<=100) {
			System.out.println("Print the marksheet");
		}
	
		int m2 = usr.getMarks1("vijay");
		System.out.println(m2);
		
	
	
		
		
	}

}
