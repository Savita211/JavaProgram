package strings;

public class ReverseEachWordString {

	public static void main(String[] args) {
		String s="java automation";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++) {//4
			for(int j=str[i].length()-1;j>=0;j--) {//10
				System.out.print(str[i].charAt(j));//str[0].charAt(9)
			}
			System.out.print(" ");
		}
	}
}
