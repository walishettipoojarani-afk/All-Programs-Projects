package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ReducemethodUsage {

	public static void main(String[] args) 
	{
		List<String> list = Arrays.asList("A","B","C","1","2","3");
		Optional<String> combinedval = list.stream().reduce((val,combine)->{return val+combine;});
		combinedval.ifPresent(s->System.out.println(s));
		Optional<String> combinedval1 = list.stream().reduce((val,combine)->{return combine+val;}); //reverse order
		combinedval1.ifPresent(System.out::println);
	//	System.out.println(combinedval1.get());
	}

}
