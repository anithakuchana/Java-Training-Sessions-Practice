package StringConstantPool;

public class StringImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "java";
		s= s+ "testing";
		
		System.out.println(s);
		
		System.out.println("-----------------");
		//String BUffer vs String builder
		
		String str = "Automation";
		String str1 = str.concat("Testing");
		System.out.println(str);
		System.out.println(str1);
		
		
		System.out.println("-----------------");
		
		
		//String builder is mutable: the content will be changed
		StringBuilder sb = new StringBuilder("Selenium");
		sb.append("Testing");
		System.out.println(sb);
		
		
	}

}
