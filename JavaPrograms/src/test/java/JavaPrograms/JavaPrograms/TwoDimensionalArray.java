package JavaPrograms.JavaPrograms;

public class TwoDimensionalArray {

	public static void main(String[] args) 
	{
		 /* > Two dimentional array means where rows and columns are available
        > Indexes are based on rows and column and it starts from 0
      */
     String x[][] = new String[3][5];
     System.out.println(x.length); // 3 is the total length of rows
     System.out.println(x[0].length); // 5 is the total number od columns
//1st row
     x[0][0] = "A";
     x[0][1] = "B";
     x[0][2] = "C";
     x[0][3] = "D";
     x[0][4] = "E";
//2nd row
     x[1][0] = "A1";
     x[1][1] = "B1";
     x[1][2] = "C1";
     x[1][3] = "D1";
     x[1][4] = "E1";
//3rd row
     x[2][0] = "A2";
     x[2][1] = "B2";
     x[2][2] = "C2";
     x[2][3] = "D2";
     x[2][4] = "E2";

     System.out.println(x[1][2]);
     System.out.println(x[2][2]);
     // print all the values in 2d array : use two for loop one is inner loop and other is outer loop

     for (int row = 0; row < x.length; row++) {
         {
             for (int col = 0; col < x[0].length; col++) {

                 System.out.println(x[row][col]);
             }
         }
     }

	}

}
