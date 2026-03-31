package javasessions;

public class TimeComplexityConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 10;
		System.out.println(a);
		// 0(1)

		int n = 10;
		for (int i = 0; i <= 5; i++) {
			System.out.println(i);
		}

		// o(n)
		// 1+n+n+n ==>3n+1(Linear Equation)
		// 3n+1 ==>3n ==>o(n)

		for (int i = 1; i <= 10; i++) {
			for (int j = 0; j <= 10; j++) {
				System.out.print(i + "" + j + " ");
			}
			System.out.println(" ");
		}

		// (1+n+n+n)(1+n+n+n) ==>(1+3n)(1+3n) ==> 1+3n+3n+9n^2
		// 1+3n+3n+9n^2 ==> 9n^2 +6n+1 ==> 3n(3n+2) ==> 9n^2 ==> O(n^2) ==> Quadratic
		// Equation
		//

		for (int a1 = 0; a1 <= 5; a1++) {
			for (int b = 0; b < 1; b++) {

				for (int c = 0; c <= 5; c++) {

					System.out.print(a1 + "" + b + "" + c + " ");
				}
				System.out.println("");
			}
			// System.out.println(" ");
		}

		// Cubic Equation: O(n^3)

	}

}
