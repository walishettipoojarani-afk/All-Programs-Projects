package Basics;

public class IncrementDecrementOperaator {

	public static void main(String[] args) 
	{
		// ++
        //--
        int i = 1;
        int j = i++; // post increment
        System.out.println(i);
        System.out.println(j);
        System.out.println("**********");
        int k = 1;
        int l = ++k; // pre increment
        System.out.println(k);
        System.out.println(l);
        System.out.println("**********");
        int a = 1;
        int b = a--; // post decrement
        System.out.println(a);
        System.out.println(b);
        System.out.println("**********");
        int c = 2;
        int d = --c; // pre decrement
        System.out.println(c);
        System.out.println(d);


	}

}
