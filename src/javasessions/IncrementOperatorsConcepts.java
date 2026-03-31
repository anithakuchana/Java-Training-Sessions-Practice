package javasessions;

import java.net.MulticastSocket;

public class IncrementOperatorsConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// ++ --

		// 1. post increment: ++

		System.out.println("******  Post Increament Concept ****  ");

		int a = 1;
		int b = a++; // give original value a to b, then increase the value of a

		System.out.println(a);// a = 1+1 = 2
		System.out.println(b);// b = a = 1

		int x = 100;
		int y = x++;
		System.out.println(x); // x = 100 --> increament to 1: 100+1 = 101
		System.out.println(y); // y = x = 100

		int c = -99;
		int d = c++;
		System.out.println(c); // c = -99+1 = -98
		System.out.println(d); // d = -99

		int p = 10; // output = 10
		System.out.println(p++); // 10
		System.out.println(p); // 11

		// Pre increment(First increase the value then it assign the value

		System.out.println("******  Pre Increament Concept ****  ");

		int i = 11;
		int j = ++i;
		System.out.println(i);
		System.out.println(j);

		int u = -999;
		int w = ++u;

		System.out.println(u); // -999+1 = -998
		System.out.println(w); // w = -998

		int t = 10;
		System.out.println(++t);
		System.out.println(t);

	}

}
