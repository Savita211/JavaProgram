package interview;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateFromString {

	public static void main(String[] args) {
		String s="automation";
		Set<Character> set=new LinkedHashSet<Character>();
		for(char ch:s.toCharArray()) {
			set.add(ch);
		}
		String finalString="";
		for(char ch:set) {
		finalString+=ch;
			}
		System.out.println(finalString);

}
}



