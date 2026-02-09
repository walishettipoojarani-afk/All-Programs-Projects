package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsIntro {

	public static void main(String[] args) 
	{
		List<Integer> numlist = Arrays.asList(18,7,9,12,45,64,98,24,11,67,73,100);

		numlist.stream().filter(s->s%2==0).forEach(System.out::println);
		
		List<String> strlist = Arrays.asList("Monalisa","NiaMilasa","dakshamika","Qawwalika","Anamika");
		strlist.stream().filter(s->s.length()>8).forEach(System.out::println);
		
		List<String> words = Arrays.asList("cup",null,"forest","sky",null,"book","theater");
		List result = words.stream().filter(s->s!=null).collect(Collectors.toList());
		System.out.println(result);
	}

}
