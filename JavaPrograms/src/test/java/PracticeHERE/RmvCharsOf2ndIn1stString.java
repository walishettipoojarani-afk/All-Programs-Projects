package PracticeHERE;

import java.lang.foreign.ValueLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RmvCharsOf2ndIn1stString {

	public static void main(String[] args) 
	{
		String str1 = "remember";
		String str2 = "memo";
		
		List<String> arrlist1 = Arrays.asList(str1.split(""));
		System.out.println(arrlist1);
		
		StringBuffer sb = new StringBuffer();
		
		for(int i=0; i<arrlist1.size();i++)
		{
			if(!str2.contains(arrlist1.get(i)))
			{
				sb.append(arrlist1.get(i));
			}
		} 
		System.out.println(sb); 	
	}
}
