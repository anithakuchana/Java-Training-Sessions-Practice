package javasessions;

public class NestedLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		10 11 12 13 14 15
//		20 21 22 23 24 25
//		30 31 32 33 34 35
//		40 41 42 43 44 45
//		50 51 52 53 54 55

		for (int i = 1; i <= 10; i++) {
			for (int j = 0; j <= 10; j++) {
				System.out.print(i + "" + j + " ");
			}
			System.out.println(" ");
		}

		System.out.println("\n********** Multiplication tables **********");

		for (int i1 = 1; i1 <= 10; i1++) {
			System.out.println("Multiplication Table of: " + i1 + "\n");

			for (int j1 = 1; j1 <= 10; j1++) {

				System.out.println(i1 + "*" + j1 + " = " + i1 * j1 + " ");
			}
			System.out.println("");
		}

		// 000 001 002 003 004 005
		// 100 101 102 103 104 105
		// 500 501 502 503 504 505

		System.out.println("\n");

		for (int a = 0; a <= 5; a++) {
			for (int b = 0; b < 1; b++) {

				for (int c = 0; c <= 5; c++) {

					System.out.print(a + "" + b + "" + c + " ");
				}
				System.out.println(" ");
			}

		}

		for (int a1 = 0; a1 <= 5; a1++) {
			for (int b1 = 0; b1 <= 5; b1++) {

				for (int c1 = 0; c1 <= 5; c1++) {

					System.out.print(a1 + "" + b1 + "" + c1 + " ");
				}
				System.out.println();
			}
			// System.out.println(" ");
		}

		System.out.println();

		for (int x = 1; x <= 6; x++) {
			for (int y = 1; y <= x; y++) {
				System.out.print(x + " ");
			}
			System.out.println("");
		}

	}

}
