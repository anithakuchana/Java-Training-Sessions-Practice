package javasessions;

public class ForLoopConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for(int i=0; i<=10; i++) {
			System.out.print(i+ " ");
		}
		
		System.out.println("\n");
		
		for(int j= 10; j>=0; j--) {
			System.out.print(j+ " ");
		}
		
		System.out.println("\n");
		
		for(char ch='a'; ch <='z'; ch++) {
			System.out.print(ch+ "=" +(byte)ch + ", ");
		}
		
		
		System.out.println("\n");
		
		for(char ch1 ='Z'; ch1 >='A'; ch1--) {
			
			System.out.print(ch1 + " = " +(byte)ch1 + ", ");
		}
		
		System.out.println("\n");
		for(int k = 0; k<=100; k++) {
			if(k%2 ==0)
				System.out.print(k + " ");
		}
		
		System.out.println( "\n \n **** print Even Numbers *** \n");
	
		String evenNumber = "";
		for (int c = 1; c<=100; c++) {
			if(c%2 ==0) {
				evenNumber = (evenNumber + c +", ");
			}
				
		}
		System.out.print(evenNumber);
		
		System.out.println( "\n \n **** print Odd Numbers *** \n");
		
		String oddNumberList = "";
		for(int d = 1; d <=100;d++){
			if(d%2 ==1) {
				oddNumberList = (oddNumberList + d + ", ");
			}
		}
		System.out.print(oddNumberList);
		
		//Print A-Z , a-z, 0-9 with the respective ASCII numbers the console one using while, do-while and for loop.
		
		System.out.println("\n");
		for(char ch2='A';ch2<='Z'; ch2++ ) {
			System.out.print(ch2 +":" +(int)ch2+ ", ");
		}
		System.out.println("\n");
		for(char ch3='a';ch3<='z'; ch3++ ) {
			System.out.print(ch3 +":" +(int)ch3+ ", ");
		}
		
		System.out.println("\n");
		for(char ch4='0';ch4<='9'; ch4++ ) {
			System.out.print(ch4 +":" +(int)ch4+ ", ");
		}
		
		
		
		
		
		
		
	}
        
}
