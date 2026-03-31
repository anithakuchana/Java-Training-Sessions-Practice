package javasessions;

public class DoWhileConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int p = 1;
		do {
			System.out.print(p + " ");// 12345678910
			p++;
		} while (p <= 10);

		do {
			System.out.println("\nWelcome to Anu");
			break;
		} while (true);
		System.out.println("Bye \n");

		char ch = 'a';
		do {
			System.out.print(ch + ":" + (byte) ch + " ");
			ch++;
		} while (ch <= 'z');

		System.out.println("\n");
		int r1 = 10;
		do {
			System.out.print(r1 + " ");
			r1--;
		} while (r1 >= 1);

		int p1 = 1;
		do {
			System.out.println("\n\nhello");// atleast one time the statement will execute
			p1++;
		} while (p1 >= 10);

		System.out.print("\n");
		int p2 = 1;
		do {
			if (p2 % 4 == 0) {
				System.out.print(p2 + " ");
			}

			p2++;
		} while (p2 <= 100);

	}

}
