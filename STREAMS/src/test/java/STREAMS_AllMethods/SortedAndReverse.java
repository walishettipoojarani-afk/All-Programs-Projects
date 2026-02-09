package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortedAndReverse {

	public static void main(String[] args) 
	{
		List<Integer> numbers = Arrays.asList(8,1,5,3,9,2,4,6,5,7);
		numbers.stream().sorted().forEach(System.out::print);
		System.out.println();
		numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);
		System.out.println();
		List<String> words = Arrays.asList("bh","pr","kt","qr","ax","ft","xi","t");
		words.stream().sorted().forEach(System.out::println);
		words.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
	}

}
