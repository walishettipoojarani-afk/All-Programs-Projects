package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SortNumbers {

	public static void main(String[] args) 
	{
		int[] input = {12,8,14,-6,-3,6,-8,-5};
		List<Integer> arrList = new ArrayList<>();
		for(int i : input)
		{
			if(i>0)
			{
				arrList.add(i);
				Collections.sort(arrList);
			}
			else
			{
				arrList.add(i);
				Collections.sort(arrList);
			}
		}
		System.out.println(arrList);
	}

}
