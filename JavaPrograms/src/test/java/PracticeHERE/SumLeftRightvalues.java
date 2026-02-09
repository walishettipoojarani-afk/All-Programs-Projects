package PracticeHERE;

import java.util.ArrayList;
import java.util.List;

public class SumLeftRightvalues {

	public static void main(String[] args) 
	{
		String num = "987656432178"; //17131107315
		int len = num.length(); //13
		int divisor = len/2; //6
		int remainder = len%2; //1
		int sum = 0;
		
		StringBuffer sb = new StringBuffer();
		
		String[] arr = num.split("");
		List<Integer> arrlist = new ArrayList<>();
		for(String value : arr)
		{
			arrlist.add(Integer.parseInt(value));
		}
		if(remainder == 1)
		{
			for(int i=0;i<divisor;i++)
			{
				sum = arrlist.get(i) + arrlist.get(i+1);
				sb.append(sum);
				i++;
			}
			sb.append("0");
			for(int i=divisor+1;i<len;i++)
			{
				sum = arrlist.get(i) + arrlist.get(i+1);
				sb.append(sum);
				i++;
			}
			
			System.out.println(sb);
		}
		else
		{
			for(int i=0;i<divisor;i++)
			{
				sum = arrlist.get(i) + arrlist.get(i+1);
				sb.append(sum);
				i++;
			}
			//sb.append("0");
			for(int i=divisor+1;i<len-1;i++)
			{
				sum = arrlist.get(i) + arrlist.get(i+1);
				sb.append(sum);
				i++;
			}
			
			System.out.println(sb);
		}
	}

}
