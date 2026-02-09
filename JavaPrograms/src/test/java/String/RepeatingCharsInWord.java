package String;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RepeatingCharsInWord {

	public static void main(String[] args)
	{
		String name = "remembers";
		String Name = "selenium java automation";
//1st method to write streams		
		//String[] characters = name.split("");
		//List<String> charlist = Arrays.asList(characters);
		//List distvalues = charlist.stream().distinct().collect(Collectors.toList());
//2nd method to write streams		
		//List<String> charlist = Arrays.asList(name.split(""));
		//List distvalues = charlist.stream().distinct().collect(Collectors.toList());
//3rd method to write streams --> you can directly assign to stream
		List<String> distvalues = Arrays.stream(name.split("")).distinct().collect(Collectors.toList());
		System.out.println(distvalues);
		for(int i=0;i<name.length();i++)
		{
			char currentchar = name.charAt(i);
			if(name.indexOf(currentchar) != i)
			{
				continue;
			}
			int count = 0;
			for(int j=0;j<name.length();j++)
			{
				if(name.charAt(j) == currentchar)
				{
					count++;
				}
			}
			System.out.println(currentchar +" : "+ count);
		}
	}

}
