import java.util.Arrays;
import java.util.Scanner;
public class Array2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int[][] arr1 = new int[3][];

        // int[][] arr = {
        //     {1,2,3},
        //     {4,7,8,9},
        //     {0,6}
        // };

        // System.out.println(arr[1][2]);

        int[][] arr1 = new int[3][];

        for(int row = 0; row<arr1.length; row++){
            // System.out.println("Enter no of cols for row " + row + ": ");
            int colsize = sc.nextInt();
            arr1[row] = new int[colsize];
            for(int col = 0; col < arr1[row].length; col++){
                arr1[row][col] = sc.nextInt();
                // System.out.print(arr1[row][col] + " ");
            }
            // System.out.println();
        }
        // System.out.println();

        //other way using tostring
        // for(int row = 0; row < arr1.length;row++){
        //     // arr1[row][] = sc.nextInt();
        //     System.out.println(Arrays.toString(arr1[row]));
        // }

        // iterating index using enhanced for loop 
        for(int[] a : arr1){
            System.out.println(Arrays.toString(a));
        }
        
    }
    
}
