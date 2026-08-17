package interview;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class DuplicatefromStringUsingSet {

	public static void main(String[] args) {
		String s="automation";
		
		List<Character> duplicates=new ArrayList<Character>();//a,t,o
		Set<Character> unique=new LinkedHashSet<Character>();
		for(char ch:s.toCharArray()) {
			if(!unique.add(ch)) {
				duplicates.add(ch);
			}
		}
		System.out.println(duplicates);
	}
}
