package String;

public class ReplaceFirstCharWithItsNextAlphabet 
{

	public static void main(String[] args)
	{
		String name = "Twincy";
	//next alphabet of each character	
		for(int i=0;i<name.length();i++)
		{
			char ch = name.charAt(i);
			char m = (char)(ch+1);
			System.out.print(m);
		}
	
	//next alphabet of 1st character
		String sentence = "Mana jardan house apartment";
		String result = "";
		String[] words = sentence.split(" ");
		for(String word : words)
		{
			char a = word.charAt(0);
			char m = (char)(a+1);
			System.out.println(m);
			result = result + m;
		}
		System.out.println(result);
		
//Replacing all occurrences of its first character with the next character in ASCII		
	String name1 = "Mana jardan house apartment";
	String[] words1 = name1.split(" ");
	for(String word1 : words1)
	{
		char first = word1.charAt(0);
		char repl = (char) (first+1);
	//The replace() method replaces ALL occurrences of the character, not just the first one.	
		//System.out.println(word1.replace(first, repl)); 
	//word1.substring(1) --> Everything from the word starting at index 1 (skips the first character)	
		String modified = repl + word1.substring(1);
		System.out.println(modified);
	}
	}
}
