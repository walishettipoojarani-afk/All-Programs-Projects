package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SwappingPOSandNEG {

	public static void main(String[] args)
	{
		int[] input = {12,8,14,-6,-3,6,-8,-5};
		List<Integer> posList = new ArrayList<>();
		List<Integer> negList = new ArrayList<>();
		for(int i : input)
		{
			if(i>0)
			{
				posList.add(i);
				Collections.sort(posList);
			}
			else
			{
				negList.add(i);
				Collections.sort(negList);
			}
		}
		System.out.println(posList);
		System.out.println(negList);
		List<Integer> result = new ArrayList<>();
		int posind=0, negind=0;
		for(int i=0;i<input.length;i++)
		{
			if(i%2==0)
			{
				result.add(posList.get(posind));
				posind++;
			}
			else
			{
				result.add(negList.get(negind));
				negind++;
			}
		}
		
//		int i=0,j=0;
//		while(i<posList.size() && j<negList.size())	
//		{
//			result.add(posList.get(i));
//			i++;
//			result.add(negList.get(j));
//			j++;
//		}
		System.out.println(result);
	}
}
