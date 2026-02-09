package String;

public class ReverseString 
{

	public static void main(String[] args)
	{
		String name = "Monalisa";
		for(int i=name.length()-1;i>=0;i--)
		{
			System.out.print(name.charAt(i));
		}
		
		StringBuffer sb = new StringBuffer(name);
		System.out.println(sb.reverse());
		
	}

}
