package SET;

import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) 
	{
		//HashSet<Integer> set = new HashSet<Integer>();
		HashSet set = new HashSet(5,(float)0.75);
		set.add(987);
		set.add(17); 
		set.add(123);
		set.add(86);
		set.add(78); //duplicates not allowed
		set.add(3);
		set.add(567);
		set.add(7);
		System.out.println(set);
		set.remove(567);
		System.out.println(set);
		System.out.println(set.isEmpty()); //false
		
	}

}
