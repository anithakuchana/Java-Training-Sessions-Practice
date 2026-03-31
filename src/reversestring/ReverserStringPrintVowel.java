package reversestring;

public class ReverserStringPrintVowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String original = "Anitha Kuchana";
		printReversedVowel(original);
	

	}
	
	public static void printReversedVowel(String str) {
		
		if(str == null) {
			return;
		}
		System.out.println( "Vowels in Reversed Order :");
		
		for(int i =str.length()-1; i >=0; i--) {
			char ch = str.charAt(i);
			
			if(isVowel(ch)) {
				System.out.println(ch + " ");
			}
		}
		
	}
	
	
	public static boolean isVowel(char ch) {
		ch = Character.toLowerCase(ch);
		
		return ch =='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}
	
	
	

}
