package PracticeHERE;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CountWordsFromString {

	public static void main(String[] args) 
	{
		String str = "hope is the only hope to keep the hope in worldfull of hope to only hope";
		String[] arr = str.split("\\s+");
		List arrList = Arrays.stream(arr).distinct().collect(Collectors.toList());
		System.out.println(arrList);
		
		for(int i=0;i<arrList.size();i++)
		{
			int count=0;
			for(int j=0;j<arr.length;j++)
			{
				if(arrList.get(i).equals(arr[j]))
				{
					count++;
				}
			}
			System.out.println(arrList.get(i) +" : "+ count);
		}
	}

}
