package PracticeHERE;

public class ReverseCharsInString {

	public static void main(String[] args) 
	{
		String name = "MahaShivaratri Festival";
	
	//1st Method using char	
		String str = "";
		for(int i=0;i<name.length();i++)
		{
			char ch = name.charAt(i);
			 str = ch + str;
		}
		System.out.println(str);
	
	//2nd Method using StringBuffer
		StringBuffer sb = new StringBuffer(name).reverse();
		System.out.println(sb);
	
	//3rd Method using StringBuilder
		StringBuilder sbuild = new StringBuilder(name).reverse();
		System.out.println(sbuild);
		
	//4th Method using reverse for loop
		for(int j=name.length()-1;j>=0;j--)
		{
			System.out.print(name.charAt(j));
		}
	}

}
