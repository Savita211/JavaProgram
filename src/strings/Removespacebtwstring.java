package strings;

public class Removespacebtwstring {

	public static void main(String[] args) {
		String s="java automation";
		
	for(int i=0;i<s.length();i++) {
		if(s.charAt(i)==' ') {
			continue;
		}
		System.out.print(s.charAt(i));
	}
	}
}
