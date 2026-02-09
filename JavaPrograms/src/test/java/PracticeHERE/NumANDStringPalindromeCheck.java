package PracticeHERE;

public class NumANDStringPalindromeCheck {

	public static void main(String[] args) 
	{
		int num = 12221;
		int onum = num;
		int rev=0;
		while(num!=0)
		{
			rev= rev*10+num%10;
			num=num/10;
		}
		System.out.println(rev);
		if(onum == rev)
			System.out.println(rev +" : "+ "this number is palindrome");
		else
			System.out.println(rev +" : "+ "this number is not a palindrome");
		
		String name = "malayalam";
		String str = "";
		for(int i=name.length()-1;i>=0;i--)
		{
			char ch = name.charAt(i);
			str = str + ch;
		}
		System.out.println(str);
		if(str.equals(name))
			System.out.println(str +" : "+ "this string is palindrome");
		else
			System.out.println(str +" : "+ "this string is not a palindrome");
	}

}
