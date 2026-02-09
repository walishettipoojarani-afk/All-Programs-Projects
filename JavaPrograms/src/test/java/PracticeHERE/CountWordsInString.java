package PracticeHERE;


public class CountWordsInString {

	public static void main(String[] args) 
	{
		String str = "I am learning java selenium java selenium java course learning java";
		String[] words = str.split(" ");
		int len = words.length; //11
		System.out.println(len);
		
		for(int i=0;i<len;i++) //I
		{	
			int count=0;
			for(int j=0;j<len;j++)
			{
				if(words[i].equals(words[j]))
				{
					count++;
				}
			}
			System.out.println(words[i] +" : "+ count); 
		}
	}
}

