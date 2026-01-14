
package arrays;

import java.util.Scanner;


public class dime2DArray {
    public static void main(String[] args) {
        int arr[][] = new int[4][4];
        System.out.println("Enter a 4 x 4 array elements: ");
        Scanner input = new Scanner(System.in);
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                arr[i][j] = input.nextInt();
                System.out.println("Enter another:");
            }
        }
        System.out.println("Your Entered a 4 x 4 array elements: ");
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
