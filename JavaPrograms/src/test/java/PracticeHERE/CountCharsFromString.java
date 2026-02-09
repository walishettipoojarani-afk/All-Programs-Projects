package PracticeHERE;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

public class CountCharsFromString {

	public static void main(String[] args) 
	{
		String str = "reminders to remember the old memories of old peoples remembarance";
		String[] arr = str.split("");
		List arrList = Arrays.stream(arr).distinct().collect(Collectors.toList());
		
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
