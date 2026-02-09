package String;

public class WordsInSentence
{

	public static void main(String[] args)
	{
		String sentence = "Java is my fav programming language";
		String[] words = sentence.split(" ");
		System.out.println(words.length);
		for(String word : words)
		{
			System.out.println(word);
			System.out.println(word.charAt(0));
		}
		
	}

}
