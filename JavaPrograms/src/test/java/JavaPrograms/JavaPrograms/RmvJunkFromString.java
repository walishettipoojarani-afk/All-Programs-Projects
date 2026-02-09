package JavaPrograms.JavaPrograms;

public class RmvJunkFromString {

	public static void main(String[] args) 
	{
	//remove all junk characters from String	
		//1st method
		String name = "+_)(*&^%$#@! poiuyzxcv 7654321";
		name = name.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(name);
		//2nd method
		String name1 = name.replaceAll("[^\\p{Alnum}]", "");
		System.out.println(name1);
		//3rd method
		String name2 = name.replaceAll("\\p{Punct}", "");
		System.out.println(name2);
		
	//Replace string1 which has string2 characters	
		String str = "#$%^& login&creds  $%@# 0987654321";
		String str1 = "#$%^& creds";
		for(int i=0;i<str1.length();i++)
		{
			char c = str1.charAt(i);
			String ch = String.valueOf(c);
			str = str.replace(ch,"");
			//System.out.println(ch);
			//str = str.replaceAll(ch + "\\p{Punct}", "");
		}
		System.out.println(str);
	}

}

/*
Line 22: str = str.replaceAll(ch + "\\p{Punct}", "");

What: THIS IS THE PROBLEMATIC LINE - attempts to use regex
Intention: Remove the character followed by any punctuation
Why it's problematic:
ch contains special regex characters like #, $, ^ which have special meaning in regex
These need to be escaped with Pattern.quote(ch) or \\Q + ch + \\E
The pattern ch + "\\p{Punct}" means "this character followed by ANY punctuation", not just the character itself
Example: # + \\p{Punct} matches #$ (# followed by $), but NOT standalone #
*/