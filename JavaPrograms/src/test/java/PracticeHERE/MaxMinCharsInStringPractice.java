package PracticeHERE;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MaxMinCharsInStringPractice {

	public static void main(String[] args) 
	{
		String str = "offeeers";
		char[] ch = str.toCharArray(); //convert string to array of chars 
		System.out.println("String : " + str); //print string --> offeeers
		
		List<Character> arr = new ArrayList<>(); //arrayList to store all string chars
	//	arr.add(ch); --> not possible to assign like this
		for(char value : ch) //assign all string chars into variable "value" 
		{
			arr.add(value); //adding each chars to List
			//System.out.print(value); //o f f e e e r s
		}
		
		int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
		List<Character> arrList = arr.stream().distinct().collect(Collectors.toList());
		System.out.println("Array List values --> " + arrList); //[o, f, e, r, s]
		for(int i=0;i<arrList.size();i++)
		{
			//System.out.println(arrList.get(i));
			int count = 0;
			for(int j=0;j<arr.size();j++)
			{
				if(arrList.get(i) == arr.get(j))
				{
					count++;
				}
			}
			System.out.println(arrList.get(i) +":"+ count);
			if(count>max) 
			{
				max=count; //3
			}
			if(count<min)
			{
				min=count; //1
			}
		}
				
		List<Character> maxChar = new ArrayList<>(arrList.size()); //5
		List<Character> minChar = new ArrayList<>(arrList.size()); //5
		for(int i=0;i<arrList.size();i++)
		{
			int count = 0;
			for(int j=0;j<arr.size();j++)
			{
				if(arrList.get(i) == arr.get(j))
				{
					count++;
				}
			}
			if(count == max) //3 == 3
			{
				maxChar.add(arrList.get(i)); //e
			}
			if(count == min) //1 == 1
			{
				minChar.add(arrList.get(i)); //o r s 
			}
		}
		for(char val : maxChar) {} //maxChar holds space not value
			System.out.println("Max repeating character :" + maxChar +" how many times :" + max);
		for(char val : minChar) {}
			System.out.println("Min repeating character :" + minChar +" how many times :" + min);
		
	}

}
