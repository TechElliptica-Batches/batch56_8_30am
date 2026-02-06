package arrays;

import java.util.Arrays;

public class ArraySortingDemo {
    public static void main(String[] args) {
        int[] arr = {99,35,55,88,78,36,72,45};

        for(int i = 1; i < arr.length ; i++){    // i = 2
            for(int j = i; j > 0 ; j--){      // j = 2 , 1
                if(arr[j-1] > arr[j]){        // arr[0] - 35 > arr[1] 55
                     int temp = arr[j-1];
                     arr[j-1] = arr[j];
                     arr[j] = temp;
                }
            }
            System.out.println(Arrays.toString(arr));
        }
        System.out.println("------ Final Array ------");
        System.out.println(Arrays.toString(arr));

    }
}
