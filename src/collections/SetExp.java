package collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetExp {

	public static void main(String[] args) {
		Set<Integer> s= new HashSet<Integer>();
		s.add(34);
		s.add(4);
		s.add(45);
		s.add(34);
		s.add(12);
		Iterator<Integer> it=s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
	
}
