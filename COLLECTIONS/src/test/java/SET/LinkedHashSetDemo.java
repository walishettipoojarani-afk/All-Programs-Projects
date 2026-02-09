package SET;

import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) 
	{
		LinkedHashSet<String> link = new LinkedHashSet<>();
		link.add("qwert");
		link.add("hgfdsa");
		link.add("poiuytrewwwwwwwwwwwwwwwwwwww");
		link.add("mnbvcxz");
		link.add("poiuytrewq");
		link.add("lkjhgfdsaaaaaaaaaaaaa");
		link.add("poiuytrewqasdfghjklkmnbvcxz");
		System.out.println(link);
		System.out.println(link.size());
		link.addFirst("first");
		link.addLast("last");
		System.out.println(link);
		link.remove("poiuytrewwwwwwwwwwwwwwwwwwww");
		System.out.println(link);
	}

}
