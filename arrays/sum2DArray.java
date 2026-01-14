
package arrays;

import java.util.Scanner;


public class sum2DArray {
    public static void main(String[] args) {
        int arr[][] = new int[4][4];
        int array2[][] = new int[4][4];
        int sum[][] = new int[4][4];
        
        System.out.println("Enter First 4 x 4 array elements: ");
        Scanner input = new Scanner(System.in);
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                arr[i][j] = input.nextInt();
                System.out.println("Enter another:");
            }
        }
        System.out.println("Enter Second 4 x 4 array elements: ");
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                array2[i][j] = input.nextInt();
                System.out.println("Enter another:");
            }
        }
        System.out.println("Your Entered first a 4 x 4 array elements: ");
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("Your Entered first a 4 x 4 array elements: ");
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                sum[i][j] = arr[i][j]+array2[i][j];
            }
            System.out.println();
        }
        
        System.out.println("Your Calculated a 4 x 4 array elements: ");
        
        for (int i= 0; i<4; i++){
            for(int j = 0; j<4; j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
