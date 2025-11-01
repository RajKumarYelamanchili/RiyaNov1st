package collections;

import java.util.ArrayList;

public class ArrayListEx {

	public static void main(String[] args) {
		
		ArrayList<String> lst = new ArrayList<String>();
		
		                  lst.add("Rohit");
		                  lst.add("Gita");
		                  lst.add("Rashmi");
		                  lst.add("Anil");
		                  lst.add(null);
		                  lst.add("Gita");
		                  lst.add(null);
		                  lst.add(null);
		                  lst.add("Gita");
		                  lst.add("Suhas");
		                  lst.add("Balaram");
		                  
		                  lst.remove(2);
							/*
							 * for(String name : lst) { System.out.println(name); }
							 */

		          int arrayListSize =       lst.size();
		          for(int i=0;i<arrayListSize;i++)
		          {
		        	  System.out.println(lst.get(i));
		          }
	}

}
