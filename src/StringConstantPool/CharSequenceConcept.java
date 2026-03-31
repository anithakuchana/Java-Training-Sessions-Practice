package StringConstantPool;

import java.util.Arrays;

public class CharSequenceConcept {
	
	
	public static void sendKeys(CharSequence... data) {
		System.out.println(Arrays.toString(data));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String data = "Anitha";
		StringBuilder sb = new StringBuilder("Automation");
		StringBuffer sbf = new StringBuffer("Labs");
		sendKeys(sb);
		sendKeys(sbf);
		sendKeys(data,sb,sbf);
		
	}

}
