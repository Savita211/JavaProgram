package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListExp {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<Integer>();
		l.add(67);
		l.add(45);
		l.add(67);
		for(Integer i:l) {
			System.out.println(i);
		}
		Iterator<Integer> it=l.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
}
