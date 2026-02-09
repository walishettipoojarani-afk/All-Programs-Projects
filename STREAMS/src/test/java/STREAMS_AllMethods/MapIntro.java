package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.List;

public class MapIntro {

	public static void main(String[] args) {
		List<String> vehicles = Arrays.asList("bus","bcar","bicycle","flightb","trabin");
		vehicles.stream().map(s->s.toUpperCase()).forEach(System.out::println);
		vehicles.stream().map(s->s.replace('b', '*')).forEach(System.out::println);
		vehicles.stream().map(s->s.length()).forEach(System.out::println);
		vehicles.stream().map(s->s.length()).map(n->n*3).forEach(System.out::println);
	}

}
