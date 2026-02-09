package STREAMS_AllMethods;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class products
{
	String prod;
	int price;
	
	public products(String prod,int price)
	{
		this.prod=prod;
		this.price=price;
	}
}
public class StreamFilterinsteadHashMap {

	public static void main(String[] args)
	{
		List<products> list = new ArrayList<products>();
		list.add(new products("Banana",200));
		list.add(new products("Mango",111));
		list.add(new products("Papaya",90));
		list.add(new products("Kiwi",120));
		Optional<products> lowest= list.stream().min(Comparator.comparingInt(s->s.price));
		lowest.ifPresent(p->System.out.println(p.prod +" : "+ p.price));
	}

}
