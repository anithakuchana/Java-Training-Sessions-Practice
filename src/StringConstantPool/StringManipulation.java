package StringConstantPool;

public class StringManipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "heiyi Hi this is my java codei";
		System.out.println(str.length());
		
		System.out.println(str.charAt(4));
		
		System.out.println(str.concat(" test"));
		
		System.out.println(str.indexOf('i')); //1st occurence of i

		//2nd occurence
		System.out.println(str.indexOf('i', str.indexOf('i')+1));//2nd occurence
		
		//3rd occurence
		System.out.println(str.indexOf('i', str.indexOf('i',str.indexOf('i')+1)+1));
		//4th occuerence
		System.out.println(str.indexOf('i', str.indexOf('i',str.indexOf('i',str.indexOf('i')+1)+1)+1));
		
		System.out.println(str.indexOf("java"));
		
		
		//trim
		String tr = "      test ";
		System.out.println(tr.trim());
		
		
		//replace
		String dob = "10-10-1990";
		System.out.println(dob.replace("-", "/"));
		
		StringBuilder sb = new StringBuilder(" testing ");
		
		System.out.println(sb.reverse());
		
		
	}

}
