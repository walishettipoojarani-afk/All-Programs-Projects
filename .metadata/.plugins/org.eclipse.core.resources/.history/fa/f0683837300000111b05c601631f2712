package MAPS;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapsDemo {

	public static void main(String[] args)
	{
		int min = Integer.MAX_VALUE;
		String Minkey = ""; 
		HashMap<String,Integer> map = new HashMap<>();
		map.put("Mango",190);
		map.put("Banana", 125);
		map.put("Kiwi", 204);
		map.put("Papaya", 111);
		List<String> keylist = new ArrayList<>(map.keySet());
		System.out.println(keylist);
		List<Integer> valuelist = new ArrayList<>(map.values());
		System.out.println(valuelist);
		List<Map.Entry<String, Integer>> entrieslist = new ArrayList<>(map.entrySet());
		System.out.println(entrieslist);
		
		for(int i=0;i<valuelist.size();i++)
		{
			int val = valuelist.get(i);
			System.out.println(val);
			if(val<min)
			{
				min=val;
			}
		}
		System.out.println("Minimum value : " + min);	
		for(Map.Entry<String,Integer> entries:entrieslist)
		{
			if(entries.getValue() == min)
			{
				Minkey=entries.getKey();
				System.out.println(Minkey +":"+ min);
			}
		}
	}

}
