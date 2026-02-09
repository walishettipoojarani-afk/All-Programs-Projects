package PracticeHERE;
import java.util.*;
import java.util.stream.Collectors;

public class MAXMINRepeatingCharsInString {

	public static void main(String[] args) 
	{
		String str = "remaining reminders remember to set reminder for me";
		String[] arr = str.split("");
		List arrList = Arrays.stream(arr).distinct().collect(Collectors.toList());
		System.out.println(arrList);
		int i,j;
		for(i=0;i<arrList.size();i++)
		{
			int count=0;
			for(j=0;j<arr.length;j++)
			{
				if(arrList.get(i).equals(arr[j]))
				{
					count++;
				}
			}
			System.out.println(arrList.get(i) +" : "+ count); 
		}
	//2nd way to find duplicate chars using Arrays
		int[] arr1 = new int[127]; 
		for(int k=0;k<str.length();k++)
		{
			arr1[str.charAt(k)] = arr1[str.charAt(k)]+1;
		}
		int max=0,min=1;
		char c = '\0';
		char c1 = '\0';
		for(int m=0;m<str.length();m++)
		{
			if(max<arr1[str.charAt(m)])
			{
				max=arr1[str.charAt(m)];
				c = str.charAt(m);
			}
			if(min==arr1[str.charAt(m)])
			{
				min=arr1[str.charAt(m)];
				c1 = str.charAt(m);
			}
		}
		System.out.println("Max repeating char: "+ c +"\t" + "Count: "+ max);
		System.out.println("Min repeating char: "+ c1 +"\t" + "Count: "+ min);
	}
}
