package LIST;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListDemo {

	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<>();
		list.add("poi");
		list.add("woi");
		list.add("moi");
		list.add("koi");
		list.add("boi");
		list.add("roi");
		
		System.out.println(list); //[poi, woi, moi, koi, boi, roi]
		list.remove(0);
		list.remove("moi");
		System.out.println(list); //[woi, koi, boi, roi]

	System.out.println(list.contains("boi")); //true
	list.add("zoi");
		for(String l:list)
		{
			System.out.println(l);
		}
		String name = "koi mil boi";
		String[] arr = name.split(" ");
		ArrayList<String> arrlist = new ArrayList<>(Arrays.asList(arr));
		list.removeAll(arrlist);
		System.out.println("after removing string2 values :" + list);
	}

}
