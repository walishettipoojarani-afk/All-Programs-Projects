package JavaPrograms.JavaPrograms;

public class MiddleCharInString {

	public static void main(String[] args) 
	{
		String num = "1234560987654321";
		char midnum = '\0';
		int len = num.length();
		int mid = len/2;
		System.out.println(len);
		for(int i=0;i<num.length();i++)
		{
			midnum = num.charAt(mid);
		}
		System.out.println("Middle number : " + midnum);
	}

}
