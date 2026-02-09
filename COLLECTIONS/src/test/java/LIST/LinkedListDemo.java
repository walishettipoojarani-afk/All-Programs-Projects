package LIST;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args)
	{
		LinkedList<Integer> linklist = new LinkedList<>();
		linklist.add(143);
		linklist.add(45);
		linklist.add(8);
		linklist.add(13);
		linklist.add(63);
		linklist.add(87);
		System.out.println(linklist.contains(8));
		System.out.println(linklist.isEmpty());
		System.out.println(linklist);
		
		String num = "123456798";
		String[] arr = num.split("");
		LinkedList<Integer> link = new LinkedList<>();
		link.addAll(linklist);
		System.out.println(link);
	System.out.println(linklist.get(2) == link.get(2)); //true
	}
}
