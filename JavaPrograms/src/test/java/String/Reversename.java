package String;

public class Reversename {

	public static void main(String[] args) 
	{
		String name = "Poojarani Rudrappa Walishetti";
		int len = name.length();
		String[] words = name.split(" ");
	//1st method	
		for(int i=0;i<words.length-1;i++)
		{
			String temp = words[i]; //poojarani
			words[i] = words[i+1]; //rudrappa
			words[i+1] = temp;
		}
		System.out.println(String.join(" ", words));
		
	//2nd method
		String reversed ="";
		for(int j=words.length-1;j>=0;j--)
		{
			reversed = reversed + words[j];
			if(j>0)
			{
				reversed = reversed + " ";
			}
		}
		System.out.println(reversed);
		
	//3rd method
		String str = "method is a function wehre we write how it has to perform";
		String[] strwords = str.split(" ");
		for(int k=strwords.length-1;k>=0;k--)
		{
			System.out.print(strwords[k] + " ");
		}
	}

}
