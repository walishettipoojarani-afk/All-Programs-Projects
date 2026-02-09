package Basics;

public class IfElsePractice {

	public static void main(String[] args) 
	{
		//Comparison operators >, <, ==, >=, <=, !=
        int a = 10;
        int b = 20;

        if (b > a)
        {
            System.out.println("a is the greatest");
        }
        else
        {
            System.out.println("b is the greatest");
        }

        int c = 100;
        int d = 200;
        if (c == d)
        {
            System.out.println("c & d are equal");
        }
        else
        {
            System.out.println("c & d are not equal");
        }
//Write a logic to find out the greatest number
        int a1 = 1000;
        int a2 = 2000;
        int a3 = 3000;
        //nested if lese
        if (a1>a2 & a1>a3)
        {
            System.out.println("a1 is the greatest");
        }
        else if(a2>a3)
        {
            System.out.println("a2 is the greatest");
        }
        else
        {
            System.out.println("a3 is the greatest");
        }

	}

}
