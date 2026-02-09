package PracticeHERE;
import java.util.*;
import java.util.stream.Collectors;
public class CountANDReverseWordsInString {

	public static void main(String[] args) 
	{
		String name = "season of mangoes is Appril and May april and may is the april and may is the season of juicy fruity mangoes";
		String[] arr = name.split("\\s+");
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
		
	//reverse words
		for(int k=arr.length-1;k>=0;k--)
		{
			System.out.print(arr[k] + " ");
		}
	}

}
