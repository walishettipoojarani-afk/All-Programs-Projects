package Basics;

import java.util.Hashtable;

public class HashTablePractice {

	public static void main(String[] args) 
	{
		 Hashtable h = new Hashtable();

	        h.put("A", "Tom");
	        h.put("B", "Hello");

	        System.out.println(h.size());

	        h.put(1, 100);
	        h.put(2, 200);

	        System.out.println(h.size());

	        System.out.println(h.get(2));
	        System.out.println(h.get("c"));

	        h.put(3, "Tom");

	        Hashtable<Integer, Integer> h1 = new Hashtable<Integer, Integer>();
	        h1.put(1,100);

	        Hashtable<String,String> h2 = new Hashtable<String, String>();
	        h2.put("A", "Tom");
	}

}
