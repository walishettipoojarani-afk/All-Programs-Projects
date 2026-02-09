package Basics;

public class LoopsPractice {

	public static void main(String[] args)
	{
		 /* looping concept is used to avoid the repetative statement
        > 1.While loop
        > Disadvantage of while loop - if we dodnt give the incremental part it will generate infinite loop. */
        int i = 1; // initialization part
        while(i<=10) // Conditional part
        {
            System.out.println(i);
           i = i + 1; // Incremental/decremental part
        }
        System.out.println("*************");
        //2. For Loop
        // i++ or i=i+1 - Increment the value by 1
        for(int j=1;j<=10;j++) //intilization,
        {
            System.out.println(j);
        }
        System.out.println("*************");
//Print 10 to 1
        for(int k=10;k>=-10;k--)
        {
            System.out.println(k);
        }
	}

}
