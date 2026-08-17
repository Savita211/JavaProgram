package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MapExp {

	public static void main(String[] args) {
		Map<Integer,String> m=new HashMap<Integer,String>();
		m.put(1, "apple");
		m.put(2, "orange");
		m.put(2,"mango");
		m.put(3,"apple");
		Iterator<Map.Entry<Integer,String>> it=m.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<Integer,String> e=it.next();
			System.out.println(e.getKey()+":"+e.getValue());
		}
	}
}
