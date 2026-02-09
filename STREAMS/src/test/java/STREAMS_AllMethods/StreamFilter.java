package STREAMS_AllMethods;

import java.util.ArrayList;
import java.util.List;

class product
{
	int id;
	String prod;
	double price;

	public product(int id,String prod,double price)
	{
		this.id=id;
		this.prod=prod;
		this.price=price;
	}
}
public class StreamFilter {

	public static void main(String[] args)
	{
		List<product> list = new ArrayList<product>();
		list.add(new product(1,"HP",25045));
		list.add(new product(2,"Mac",42012));
		list.add(new product(3,"Hitachi",45180));
		list.add(new product(4,"Bosch",70450));
		list.add(new product(5,"Lenovo",69999));
		list.add(new product(6,"Dell",93412));
		
		list.stream().filter(s->s.price > 50000).forEach(p->System.out.println(p.price));

	}

}
