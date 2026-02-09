package STREAMS_AllMethods;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class employee
{
	int empId;
	String empName;
	double empSalary;
	
	public employee(int empId,String empName,double empSalary)
	{
		this.empId=empId;
		this.empName=empName;
		this.empSalary=empSalary;
	}
}

public class StreamsMap {

	public static void main(String[] args)
	{
		List<employee> emplist = Arrays.asList(
				new employee(101,"Alex",13125),
				new employee(101,"Peter",33103),
				new employee(101,"Xavier",10121),
				new employee(101,"Mischel",5128),
				new employee(101,"Sirian",92156)
				);
		emplist.stream().filter(s->s.empSalary > 20000).forEach(sal->System.out.println(sal.empSalary));
		Optional<employee> lowest = emplist.stream().min(Comparator.comparingDouble(s->s.empSalary));
		lowest.ifPresent(s->System.out.println("lowest salary: "+s.empSalary));
	}

}
