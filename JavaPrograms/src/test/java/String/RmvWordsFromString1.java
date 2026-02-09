package String;

import java.util.Arrays;
import java.util.List;

public class RmvWordsFromString1 {

	public static void main(String[] args) 
	{
		String sentence = "member has no valid crentials";
		String str = "no is remember has have";
		List<String> arrlist = Arrays.asList(sentence.split(" "));
		List<String> arrlist1 = Arrays.asList(str.split(" "));
		
		StringBuffer sb = new StringBuffer();
		for(int i=0;i<arrlist.size();i++)
		{
			if(!arrlist1.contains(arrlist.get(i)))
			{
				sb.append(arrlist.get(i) + " ");
			}
		}
		System.out.println(sb);
	}

}
