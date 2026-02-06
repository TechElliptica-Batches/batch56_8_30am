package arrays;

import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        // HashSet, LinkedHashSet, TreeSet
        // don't allow duplicate value , not a index collection
        // HashSet - not ordered
        // LinkedHashSet - ordered   -  Linked - sequential
        // TreeSet = sorted
        // What is the basic difference between List and Set ? - 90%
        // What is differne between HashSet, LinkedHashSet and TreeSet
        // What is difference between ArrayList and LinkedList

        TreeSet<Integer> ar = new TreeSet<Integer>();
        Scanner scan = new Scanner(System.in);
        while(true){
            int numToAdd = scan.nextInt();
            ar.add(numToAdd);
            System.out.println(ar);
        }
    }
}
