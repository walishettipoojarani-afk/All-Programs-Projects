package Arrays;

import java.util.ArrayList;

public class ArrayListPractice {

	public static void main(String[] args) 
	{
		//resizeable array
        //It can grow or shrink in size when you add or remove elements
        //its tore objects

		ArrayList ar = new ArrayList();

        ar.add(100); //0
        ar.add(200); //1
        ar.add(300); //2

        System.out.println(ar.size());

        ar.add(400); //3
        ar.add(500); //4

        System.out.println(ar.size());

//Any datatype can be added

        ar.add("Tom"); //5
        ar.add(12.33); //6
        ar.add('M'); //7



        System.out.println(ar.size());

        ar.remove(7);

        System.out.println(ar.size());

        System.out.println(ar.get(4));

        System.out.println(ar.get(7));
        //  System.out.println(ar.get(8)); //IndexOutOfBoundsException is thrown
// To print all the values of ArrayList : For loop is used

        System.out.println("*********");

        for(int i=0; i<ar.size(); i++){

        System.out.println(ar.get(i));

    }

        ArrayList<Integer> ar1 = new ArrayList<Integer>();
        ar1.add(100);
        ar1.add(200);
        ar1.add(300);
        // ar1.add("Tom"); Only integer can be added in this perticular arraylist
        System.out.println("********");
        System.out.println(ar1.size());

        System.out.println("********");
        ArrayList<String> ar2 = new ArrayList<String>();
        ar2.add("Tom"); //Only string is allowed
        System.out.println(ar2.size());
        System.out.println(ar2.get(0));


	}

}
