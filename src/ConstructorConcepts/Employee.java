package ConstructorConcepts;

public class Employee {

	// global variables
	String name;
	int age;
	double salary;
	boolean isActive;
	char gender;
	String dob;
	String city;

	// Constructor of this class
	// 1. constructor name will be same as the class name
	// 2. Constructor cannot return anything ..no void, no return
	// 3. constructor we never write the business/application logics inside
	// 4. Constructor is used to initialize the class instance variables
	// 5. it looks like a function but it is not a function
	// 6. it will be called when we create the object of the class
	// 7. Constructor can be overloaded

	// public Employee() {
	// System.out.println("default constrcutor");
	// }
	//
	// public Employee(int a) {
	// System.out.println("1 parameter " + a);
	// }
	//
	// public Employee(int a, String b) {
	// System.out.println("2 parameter " + a + b);
	// }

	// AC: you have to create the emp registration via registration form
	// rules:
	// 1. Emp can be registered with name, age, city
	// 2. Emp can be registered with name, age, city, gender
	// 3. Emp can be registered with name, age, dob, city
	// 4. Emp can be registered with name, age, city. isActive, gender

	// local variables
	public Employee(String name, int age, String city) {
		// global variable = local variable
		// this.G = L
		this.name = name;
		this.age = age;
		this.city = city;

	}

	public Employee(String name, int age, String city, char gender) {
		// global variable = local variable
		// this.G = L
		this.name = name;
		this.age = age;
		this.city = city;
		this.gender = gender;

	}

	public Employee(String name, int age, char gender, String city) {

		this.name = name;
		this.age = age;
		this.gender = gender;
		this.city = city;
	}

	public Employee(String name, int age, String dob, String city) {

		this.name = name;
		this.age = age;
		this.dob = dob;
		this.city = city;
	}

	public Employee(String name, int age, double salary, boolean isActive, char gender, String dob, String city) {
		super();
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isActive = isActive;
		this.gender = gender;
		this.dob = dob;
		this.city = city;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee e1 = new Employee("tom", 25, "pune");
		System.out.println(e1.name + " " + e1.age + " " + e1.city);

		Employee e2 = new Employee("anitha", 35, "aldie", 'f');
		System.out.println(e2.name + " " + e2.age + " " + e2.city + " " + e2.gender);

		Employee e3 = new Employee("lucky", 45, "01-01-1990","ashburn");
		System.out.println(e3.name + " " + e3.age + " " + e3.city + " " + e3.dob);
		
		Employee e4 = new Employee("Amu", 15, 25436.32,true,'m', "12-25-8563","herndon");
		System.out.println(e4.name + " " + e4.age + " " + e4.salary + " " + e4.isActive+" "+e4.gender+ " "+ e4.dob+ " "+ e4.city );

	}

}
