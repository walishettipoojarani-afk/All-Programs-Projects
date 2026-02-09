package JavaPrograms.JavaPrograms;

public class Palindrome {

	public static void main(String[] args) 
	{
		int num = 12291;
		int onum = num;
		int rev = 0;
		while(num!=0)
		{
			rev = rev*10 + num%10;
			num = num/10;
		}
		if(onum == rev)
		{
			System.out.println("palindrome");
		}
		else
			System.out.println("not a palindrome");
	}

}
