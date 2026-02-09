package PracticeHERE;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RmvDupliFromString {

	public static void main(String[] args)
	{
		String str = "remember to remind me";
		List result = Arrays.asList(str.split("")).stream().distinct().collect(Collectors.toList());
		System.out.println(result);
	}

}
