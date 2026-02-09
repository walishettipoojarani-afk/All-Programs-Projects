package Arrays;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class SwapPosNegNum
{
	public static void main(String[] args)
	{
		int[] input = {12,8,14,-6,-3,6,-8,-5,-2,2,9};
		List<Integer> pos = new ArrayList<>();
		List<Integer> neg = new ArrayList<>();
		for(int val : input)
		{
			if(val>0)
			{
				pos.add(val);
				Collections.sort(pos);
			}
			else
			{
				neg.add(val);
				Collections.sort(neg);
			}
		}
		System.out.println(pos);
		System.out.println(neg);
		
		List<Integer> result = new ArrayList<>();
		int i=0,j=0;
		while(i<pos.size() && j<neg.size())
		{
			result.add(pos.get(i));
			i++;
			result.add(neg.get(j));
			j++;
		}
		while(i<pos.size())
		{
			result.add(pos.get(i));
			i++;
		}
		while(j<neg.size())
		{
			result.add(neg.get(j));
			j++;
		}
		System.out.println(result);
	}
}
