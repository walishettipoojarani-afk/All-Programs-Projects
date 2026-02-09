package String;

public class StringPalindrome
{

	public static void main(String[] args)
	{
		String name = "MALAYALAM";
		String rev = "";
		for(int i=name.length()-1;i>=0;i--)
		{
			 rev = rev+name.charAt(i);
		}
		if(name.equals(rev))
			System.out.println("String is Palindrome");
		else
			System.out.println("String is not Palindrome");
	}

}
