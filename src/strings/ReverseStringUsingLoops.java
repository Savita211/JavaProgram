package strings;

public class ReverseStringUsingLoops {

	public static void main(String[] args) {
//		String s1="automation";
//		String s2="";
//		for(int i=s1.length()-1;i>=0;i--) {
//			s2=s2+s1.charAt(i);
//		}
//		System.out.println(s2);
		
		String s="java automation";
		for(int i=s.length()-1;i>=0;i--) {
			System.out.print(s.charAt(i));
		}
	}
}
