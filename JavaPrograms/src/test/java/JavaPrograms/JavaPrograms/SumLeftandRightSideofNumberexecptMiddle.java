package JavaPrograms.JavaPrograms;

import java.util.ArrayList;
import java.util.List;

public class SumLeftandRightSideofNumberexecptMiddle {

	public static void main(String[] args) 
	{
		String number = "987656432178"; //371911
		String[] arr = number.split("");
		int len = number.length();
		int divisor = len/2; //4
		int remainder = len%2; //1
		int sum = 0;
		
		StringBuffer sb = new StringBuffer();
		List<Integer> list = new ArrayList<>(); //created empty arraylist to store integer values
		for(String value : arr)
		{
			list.add(Integer.parseInt(value)); //converting string to integer
		}
		if(remainder == 1)
		{
			for(int i=0;i<divisor;i++)
			{
				sum = list.get(i) + list.get(i+1);
				sb.append(sum);
				i++;
			}
			sb.append(remainder);
			
			for(int i=divisor+1;i<len;i++)
			{
				sum = list.get(i) + list.get(i+1);
				sb.append(sum);
				i++;
			}
			System.out.println(sb);
		}
		else
		{
			for(int i=0;i<divisor;i++)
			{
				sum = list.get(i) + list.get(i+1);
				sb.append(sum);
				i++;
			}
		//	sb.append(remainder);
			
			for(int i=divisor+1;i<len-1;i++)
			{
				sum = list.get(i) + list.get(i+1);
				sb.append(sum);
				i++;
			}
			System.out.println(sb);
		}
	}

}
