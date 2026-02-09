package String;

public class LastCharOfEachWord 
{

	public static void main(String[] args) 
	{
		String sentence = "Java is a programming language";
		String[] words = sentence.split(" ");
		for(String word : words)
		{
			int len = word.length()-1;
			System.out.println(word.charAt(len));	
		}
	}
}
