package PracticeHERE;

public class NegNumInARRAY {

	public static void main(String[] args)
	{
		int[] arr = {-1,-20,30,40,50,-8};
		int temp=0;
		int len = arr.length;
		for(int i=0;i<len;i++)
		{
			if((arr[i]) < 0 )
			{
				temp = arr[i];
				System.out.println(temp);
			}
		}
	}

}
