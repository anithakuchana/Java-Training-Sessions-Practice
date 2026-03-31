package javasessions;

public class StringConcatenation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "I love java programming";
		System.out.println(s);
		
		int a = 100;
		int b = 200;
		
		String x = "hello";
		String y = "Selenium";
		
		System.out.println(a+b);
		System.out.println(x+y);
		System.out.println("a+b+x+y: "+ a+b+x+y);
		System.out.println("x+y+a+b: "+ x+y+a+b);
		System.out.println("x+y+(a+b): "+ x+y+(a+b));
		System.out.println("a+b+x+y+(a+b): "+ a+b+x+y+(a+b));
		System.out.println("(a+b)+x+y+(a+b): "+ (a+b)+x+y+(a+b));
		
		
		double d1 = 12.33;
		double d2 = 42.36;
		
		System.out.println(a+b+x+y+d1+d2);
		System.out.println(a+b+x+y+(d1+d2));
		
		char ch1 = 'a';
		String s1 = "Testing";
		
		System.out.println(ch1+s1);
		
		boolean flag = true;
		String name = "ani";
		System.out.println(flag + name);
		
		System.out.println('a'%2);
		
		
		
		
		
	}

}
