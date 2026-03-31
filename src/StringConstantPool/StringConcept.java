package StringConstantPool;

public class StringConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String x = "selenium";
		String y = x+" Automation";
		System.out.println(y); 
		
		//String Literals
		String s1 = "java";
		String s2 = "java";
		
		//using new keyword: heap object
		String s3 = new String("java");
		String s4 = new String("java");
		
		String s5 = "java";
		
		
		System.out.println(s1==s2);
		System.out.println(s1==s5);
		System.out.println(s2==s5);
		
		System.out.println(s1==s3);
		System.out.println(s1.equals(s3));
		System.out.println(s1==s4);
		
		System.out.println(s3==s4);
		
		

	}

}
