package javasessions;

public class WhileLoopsConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("*********** While Loop Concept ********\n");

		int i = 1;
		while (i <= 10) {
			System.out.print(i + ", ");
			i++;
		}

		System.out.println("\n");
		char ch = 'a';
		while (ch <= 'z') {
			System.out.print(ch + ", ");
			ch++;
		}

		System.out.println("\n");
		char ch1 = 'Z';
		while (ch1 >= 'A') {
			System.out.print(ch1 + ", ");
			ch1--;
		}
		System.out.println("\n");
		int a = 0;
		while (a <= 100) {
			if (a % 3 == 0)
				System.out.print(a + ", ");
			a++;
		}

		// Print A-Z , a-z, 0-9 with the respective ASCII numbers the console one using
		// while, do-while and for loop.

		System.out.println("\n");

		char ch2 = 'a';
		while (ch2 <= 'z') {
			System.out.print(ch2 + ":" + (int) ch2 + ", ");
			ch2++;
		}

		System.out.println("\n");

		char ch3 = 'A';
		while (ch3 <= 'Z') {
			System.out.print(ch3 + ":" + (int) ch3 + ", ");
			ch3++;
		}

		System.out.println("\n");

		char ch4 = '0';
		while (ch4 <= '9') {
			System.out.print(ch4 + ":" + (int) ch4 + ", ");
			ch4++;
		}

	}

}
