package StaticUsage;

class parent
{
	static void display()
	{
		System.out.println("I am static method from Parent");
	}
	void dis()
	{
		System.out.println("I am normal method from Parentclass");
	}
}
class child extends parent
{
	static void display()
	{
		System.out.println("I am static method from Child");
	}
	void dis()
	{
		System.out.println("I am normal method from Chilldddclass");
	}
}

public class StaticCheck 
{
	public static void main(String[] args)
	{
		parent p = new parent();
		parent p1 = new child();
		child c = new child();
		p.display(); //parent
		c.display(); //child
		p1.display(); //parent
		p.dis(); //parent
		c.dis(); //child
		p1.dis(); //child
	}

}
