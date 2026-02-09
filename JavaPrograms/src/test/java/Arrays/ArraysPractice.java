package Arrays;

public class ArraysPractice {

	public static void main(String[] args) 
	{
		//Array Concept : To store similar data types in single variable.
        // 1.Integer Array
        int i[] = new int[4];
        /*one array is created and 4 locations will be created
          > Lowest index/bound = 0
          > Highest index/bound = 3
          > One Dimensional array
          Disadvantages of array
          1. Size is fixed : It is called static array, we cant store more than the assigned values
          To overcome this problem collection : Arraylist,hash lists and uses dynamic array
          2. Stores only similar data types values : only store int or double or char or boolean or string
          To overcome this problem we use object array */
        i[0] = 10;
        i[1] = 20;
        i[2] = 30;
        i[3] = 40;
        System.out.println(i[0]);
        System.out.println(i[1]);
        System.out.println(i[2]);
        System.out.println(i[3]);
        // System.out.println(i[4]); ArrayIndexOutOfBoundsException is thrown because till three only will print
        System.out.println(i.length); // Size/ length of the array

        //Print all the values of array : Need to use for loop concept
        System.out.println("**********");
        for (int j = 0; j < i.length; j++) {
            System.out.println(i[j]);
        }
        System.out.println("*********");
//2.Double array
        double d[] = new double[3];
        d[0] = 10.10;
        d[1] = 20.25;
        d[2] = 30.40;
        System.out.println(d[1]);
        System.out.println("*********");
        //3.Char array
        char c[] = new char[3];
        c[0] = 'a';
        c[1] = 1;
        c[2] = '$';
        System.out.println(c[2]);
        System.out.println("**********");
        //4.Boolean array
        boolean b[] = new boolean[2];
        b[0] = true;
        b[1] = false;
        System.out.println(b[1]);
        System.out.println("**********");
        //5.String array
        String s[] = new String[2];
        s[0] = "Twincy";
        s[1] = "Jithu";
        System.out.println(s[1]);
        System.out.println(s.length);
        System.out.println("******");
        /*6.Object array : Object is a class, and it is the most super class available among all classes in java
        it is used to store different datatypes values */
        Object ob[] = new Object[6];
        ob[0] = "Tom";
        ob[1] = 25;
        ob[2] = 165.5;
        ob[3] = "10 / 10 / 1990";
        ob[4] = 'M';
        ob[5] = "London";
        System.out.println(ob[5]);
        System.out.println(ob.length);
        System.out.println("**********");
        for (int n = 0; n < ob.length; n++) {
            System.out.println(ob[n]);
        }


	}

}
