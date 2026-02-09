package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindingMethods {

	public static void main(String[] args)
	{
		List<String> list = Arrays.asList("two","three","four","five","one","one");
		Optional<String> any = list.stream().findAny();
		System.out.println(any);
		System.out.println(any.get());
		Optional<String> first =list.stream().findFirst();
		System.out.println(first);
		System.out.println(first.get());
	}

}
