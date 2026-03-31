package javasessions;

public class IncrementDecrementExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i = 11;
		int j = i++ + ++i;
		//i++ : 11 , ++i = 13 ; j = 11+13 = 24
		
		System.out.println(i); //12+1 = 13
		System.out.println(j); // 11+13 =  24
		
		int a = 11;
		int b = 22;
		
		int c = a + b + a++ + b++ + ++a + ++b;
		
		// a = 11 ; b = 22; a++ = 11+1 = 12; b++ 22+1 = 23; ++a = 1+12= 13; ++b = 1+23 = 24
		
		System.out.println("a :" + a);
		System.out.println("b :" + b);
		System.out.println("c :" + c);
		
		int x = 0;
		int y = x++ - --x + ++x - x--;
		//       0 - 0 +  1 - 1
		
		System.out.println(x);
		System.out.println(y);
		
//		boolean b2= true;
//		b2++;
//		System.out.println(b2);
//		
		int i1=1, j1=2, k1=3;
		int m = i1-- -j1-- -k1--;
	//			0 - 1 -2
		
		System.out.println("i1= "+i1);
		System.out.println("j1= "+j1);
		System.out.println("k1= "+k1);
		System.out.println("m= "+m);
		
		int a1 =1, b1=2;
		System.out.println(--b1 - ++a1 + ++b1 - --a1);
		
		//--b1 = 1 , ++a = 2, ++b= 2, --c= 1
		//1-2+2-1
		
		
		int i3=19, j3=29, k3=9;
		int m3 = i3-- - j3-- - k3--;
		// i--18 - 28 -8
		
		System.out.println("i3= "+i3);
		System.out.println("j3= "+j3);
		System.out.println("k3= "+k3);
		System.out.println("m3= "+m3);
		
		int m2 = 0, n2 = 0;
		int p2 = --m2 * --n2 * n2-- * m2--;
		
		//-1 * -1 * 0 * 0
		System.out.println(p2);
				
		
		int a5 = 1;
		a5 = a5++ + ++a5 * --a5 -a5--;
//		1 + 3 * 2 - 2
		System.out.println(a5);
		
		
//		int a6 = 11++; //Invalid operator
//		System.out.println(a6);
//		

		int ch = 'A'; //65
		System.out.println(ch++);//65
		
		
		char ch1 = 'A';
		System.out.println(++ch1);//66
		
		
		double d =1.5, D=2.5;
		
		System.out.println(d++ + ++D);
		System.out.println(d);
		System.out.println(D);
		
		//1.5 + 1+2.5 
		
	}

}
