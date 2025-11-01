package collections;

import java.util.HashMap;
import java.util.HashSet;

public class HashMapEx {

	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		     hm.put(3, "Raj");
		     hm.put(2, "Ramesh");
		     hm.put(1, "Shobha");
		     hm.put(3, "Kumar");
		     hm.put(5, "Raj");
		     hm.put(null, "Sushil");
		     hm.put(null, "Ravi");
		     hm.put(51, "Raj");
		     hm.put(8,null);
		     hm.put(81,null);
		     
		     System.out.println(hm);
		

	}

}
