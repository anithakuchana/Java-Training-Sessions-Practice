package javasessions;

import java.util.Arrays;

public class ArrayConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i[] = new int[4];
		i[0] = 10;
		i[1] = 20;
		i[2] = 30;
		i[3] = 40;
		// i[4] = 50; --> it will store only 4 (0,1,2,3)

		System.out.println(i[0]);
		System.out.println(i[2]);
		System.out.println(i[3]);
		// System.out.println(i[4]); ==> ArrayIndex Out of Bound --> AIOB --> Run time
		// Exception
		System.out.println(Arrays.toString(i));

		System.out.println("*****Int ARRAY ********");

		int p[] = new int[4];
		p[0] = 10;
		p[2] = 20;

		System.out.println(p[0]);
		System.out.println(p[1]); // it will give 0
		System.out.println(p[2]);
		System.out.println(p[3]);// it will give 0

		System.out.println(Arrays.toString(p));

		System.out.println("*******Byte ARRAY *********");

		// Byte Array

		byte b[] = new byte[4]; // 0-1; li=0; hi=1; l=2;
		b[0] = 2;
		b[2] = 5;
		b[1] = 127;
		System.out.println(b[0]);
		System.out.println(b[1]);
		System.out.println(b[2]);
		System.out.println(Arrays.toString(b));

		System.out.println("*******Short ARRAY ************");

		// short array
		short sh[] = new short[2]; // 0-2; li=0;hi=2;l=3;
		System.out.println(Arrays.toString(sh));

		System.out.println("********FLOAT ARRAY *****");

		// float array
		float marks[] = new float[5]; // 0-4; li=0; hi=4; l=5;

		marks[0] = 12.33f;
		marks[1] = 52.39f;
		marks[2] = 45.63f;
		marks[4] = 100;

		System.out.println(marks[0]);
		System.out.println(marks[1]);
		System.out.println(marks[2]);
		System.out.println(marks[3]); // 0.0
		System.out.println(marks[4]);
		System.out.println(Arrays.toString(marks));

		System.out.println("********CHAR ARRAY *****");

		char name[] = new char[5]; // 0-3; li=0; hi=3; l=4;

		name[0] = 'v';
		name[1] = 'a';
		name[4] = 'r';
		System.out.println(name[0]);
		System.out.println(name[1]);
		System.out.println(name[2]); // empty value
		System.out.println((int) name[3]);// empty value -0
		System.out.println(name[4]);
		// System.out.println(name);

		System.out.println(Arrays.toString(name));
		System.out.println("\n********String ARRAY *****");

		String browser[] = new String[4]; // 0-3; li=0;hi=3;l=4;

		browser[0] = "Chrome";
		browser[1] = "firefox";
		browser[2] = "edge";

		System.out.println(browser[0]);
		System.out.println(browser[1]);
		System.out.println(browser[2]);
		System.out.println(browser[3]);
		// System.out.println(browser); it will give memory
		// System.out.println(browser[4]); //AIOB

		System.out.println(Arrays.toString(browser));

		for (int k = 0; k < browser.length; k++) {
			System.out.println(browser[k]);
		}

		// to print all the values of array : iteration of the array:using for loop

		System.out.println("\n************************\n");

		// 1. Index based loop:

		int m[] = new int[4];
		m[0] = 10;
		m[1] = 20;
		m[2] = 30;
		m[3] = 40;
		System.out.println("Lenght of the array is:" + m.length);

		for (int a = 0; a <= m.length - 1; a++) {
			System.out.println(m[a]);

		}

		// int c[]= new int[-1]; //negative Array size execption
		// System.out.println(c);
		int c[] = new int[0];

	}

}
