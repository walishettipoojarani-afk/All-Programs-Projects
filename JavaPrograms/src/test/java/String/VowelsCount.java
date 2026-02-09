package String;

public class VowelsCount
{

	public static void main(String[] args) 
	{
		String name = "automationproject";
		Integer c = 3; 
		Integer c1 = 3;
		
		Integer t2 = new Integer(3);
		if(c == t2)
		{
			System.out.println("Yes");
		}
		else
			System.out.println("No");
		
		
		int count=0;
		for(int i=0;i<name.length();i++)
		{
			char ch = name.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			count++;
		}
		System.out.println(count);
	}

}
