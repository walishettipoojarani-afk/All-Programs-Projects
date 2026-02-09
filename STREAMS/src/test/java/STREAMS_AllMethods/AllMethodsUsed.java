package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class AllMethodsUsed {

	public static void main(String[] args) 
	{
		List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20);
		numbers.stream().filter(n->n%2==0).forEach(System.out::println);
		//numbers.stream().filter(n->n%2==0).forEach(p->System.out.println("Even Numbers : " + p));
		System.out.println("limited counts below:");
		numbers.stream().limit(10).forEach(System.out::println);
		long count = numbers.stream().filter(n->n%2==0).count();
		System.out.println("Count of the even numbers: "+count);
		Optional<Integer> minval = numbers.stream().min((val1,val2)->{return val1.compareTo(val2);});
		minval.ifPresent(System.out::println); //prints min value
		System.out.println(minval.get()); //prints min value
		Optional<Integer> maxval = numbers.stream().max((val1,val2)->{return val1.compareTo(val2);});
		maxval.ifPresent(System.out::println); //prints max value
		System.out.println(maxval.get()); //prints max value 
	}

}
