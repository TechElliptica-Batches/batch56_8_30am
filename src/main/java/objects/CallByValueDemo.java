package objects;

import java.util.List;

public class CallByValueDemo {
    // variable - data type , call by value
    // value - clone copy

    // object - call by ref , original copy
    public static void main(String[] args) {
        //int a = 10;
        int[] ar = new int[1];
        for(int i = 1; i < 100 ; i++) {
            //ar[0] = 10;
            //System.out.println(ar[0]);
            updateMe(ar);
            //System.out.println(ar[0]); // 10, 20
            updateMe1(i);
        }
    }

    public static void updateMe(int[] ar){
        ar[0] = 20;
    }
    public static void updateMe1(int i){
        i = 20;
    }
}


