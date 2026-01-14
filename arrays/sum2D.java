package arrays;

import java.util.Scanner;

public class sum2D {
    public static void main(String[] args) {
        int arr[][] = {{9,8,7,3},{7,3,4,2},{5,9,3,8}};
        int array2[][] = {{4,8,3,2},{7,2,1,6},{5,5,2,1}};
        int sum[][] = new int[3][4];
        
        for (int i= 0; i<3; i++){
            for(int j = 0; j<4; j++){
                sum[i][j] = arr[i][j]+array2[i][j];
            }
            System.out.println();
        }
        
        System.out.println("Your Calculated a 3 x 4 array elements: ");
        
        for (int i= 0; i<3; i++){
            for(int j = 0; j<4; j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
    }
}