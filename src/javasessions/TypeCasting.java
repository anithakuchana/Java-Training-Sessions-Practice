package javasessions;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		long k = 56485656565L;
		byte a = (byte) k;
		System.out.println(a);

		int total = 100;
		byte total1 = (byte) total;
		System.out.println(total1);

		int price = 9000;
		float pr = price;
		System.out.println(pr);

		byte e = 100;
		double d = e;
		System.out.println(d);

		double d1 = 12.33;
		byte b1 = (byte) d1;
		System.out.println(b1);

		double d2 = 300.44;
		byte b2 = (byte) d2;
		System.out.println(b2);

		long bill = 4000;
		float bg = bill;
		System.out.println(bg);

		byte x1 = 50;
		byte x2 = 20;
		int x3 = (x1 * x2);
		System.out.println(x3);// it will automatically take int 

		byte vc = 65;
		char cv = (char) vc;
		System.out.println(cv);
		
		
		
		

	}

}
