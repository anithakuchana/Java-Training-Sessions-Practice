package reversestring;

public class ReverseStringConcept {

	//using backward loop
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String original = "Anitha Kuchana";
		String reversed = reverseString(original);
		System.out.println(reversed);
		
		String reveredSb = reverseStringBuilder(original);
		System.out.println(reveredSb);
		
	}
	
	
	public static String reverseString(String str) {
		
		if(str == null) {
			return null;
		}
		
		String result = "";
		for(int i = str.length()-1; i >= 0 ; i--) {
			result= result + str.charAt(i);
		}
		return result;
	}
	
	//using String Builder
	public static String reverseStringBuilder(String str) {
		
		if(str == null) {
			return null;
		}
		
		StringBuilder sb = new StringBuilder();
		for(int i = str.length()-1; i >= 0 ; i--) {
			sb.append(str.charAt(i));
			
		}
		return sb.toString();
	}

}
