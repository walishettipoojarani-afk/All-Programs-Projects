package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;

public class MatchingMethods {

	public static void main(String[] args)
	{
	/*	Set<String> words = new HashSet<>();
		words.add("More grapes");
		words.add("One Mango");
		words.add("One Pears");
		words.add("Two Papaya");
		words.add("Three Kiwi"); */
		
	List<String> words = Arrays.asList("One Pig","Two Crows","Three Monkeys","One Cow");
	//anyMatch expects any 1 of the value should be matched	
		boolean result = words.stream().anyMatch(val-> {return val.startsWith("One");});
		System.out.println(result);
	//allMatch expects all the elements to be matched	
		result = words.stream().allMatch(val-> {return val.startsWith("One");});
		System.out.println(result);
	//noneMatch expects none of the elements should be matched	
		result = words.stream().noneMatch(val-> {return val.startsWith("Five");});
		System.out.println(result);
	}

}
