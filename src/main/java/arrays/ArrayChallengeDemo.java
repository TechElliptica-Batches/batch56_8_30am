package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayChallengeDemo {
    public static void main(String[] args) {
        // Once array is created, we cannot change its size
        int[] ar = new int[3];
        Scanner scan = new Scanner(System.in);
        int index = 0;
        while(true){
            int numToAdd = scan.nextInt();
            ar[index] = numToAdd;
            System.out.println(Arrays.toString(ar));
            index++;
        }
    }
}
