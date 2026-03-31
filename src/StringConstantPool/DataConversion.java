package StringConstantPool;

public class DataConversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//1. String to Int conversion
		
		String x = "100";
		System.out.println(x+10);
		
		
		//using interger - parseInt
		
		int i = Integer.parseInt(x);
		System.out.println(i+20);
		
		String y = "100A";
		//int j = Integer.parseInt(y); 
		//System.out.println(j+20); //NumberFormatException
		
		
		//string to int
		int p = 100;
		String p1 = p+"";
		System.out.println(p1);
		
		String p2 = String.valueOf(p);
		System.out.println(p2);
		
		//boolean --> String
		boolean flag = true;
		String fg = String.valueOf(flag);
		System.out.println(fg);
		
	}

}
