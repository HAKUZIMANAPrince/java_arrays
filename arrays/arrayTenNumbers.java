
package arrays;

import java.util.Scanner;

public class arrayTenNumbers {
    public static void main(String[] args){
        int sum = 0;
        int arr[]= new int[10];
        
        System.out.println("Enter numbers: ");
        Scanner input = new Scanner(System.in);
        for(int i=0; i<10; i++){
            arr[i] = input.nextInt();
            sum += arr[i];
        }
        System.out.println("Here is the entered numbers: ");
        for(int i=0; i<10; i++){
            System.out.println(arr[i]);
        }
        System.out.println("The sum is: "+sum);
    }
}
