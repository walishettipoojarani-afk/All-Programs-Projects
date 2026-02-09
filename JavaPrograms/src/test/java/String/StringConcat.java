package String;

public class StringConcat {

	public static void main(String[] args)
	{
		int a = 100;
		int b = 200;

		String x = "Hello";
		String y = "World";

		double c = 10.33;
		double d = 12.33;
		// + sign is known as string concatenation operator
		System.out.println(a + b);
		System.out.println(x + y);
		// string concatenation is used for combine two or more strings
		System.out.println(a + b + x + y);
		// Whenever adding a integer with string it will add seperately
		System.out.println(x + y + a + b);
		System.out.println(x + y + (a + b));
		System.out.println(c + d);
		System.out.println(x + y + c + d);
		System.out.println(a);
		System.out.println("Hello Word");
		System.out.println("The value of a is :" + a);
		// Diff b/w println & print Println is used to print on the console with a new
		// line, print is used to print on the sonsole
		System.out.print("Hello World");
		System.out.println("Hello Selenium");
	}

}
