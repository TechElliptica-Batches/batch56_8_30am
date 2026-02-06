package arrays;

public class ArrayDemo {
    public static void main(String[] args) {

        // datatype

        // math, science, arts
        int[] student1marks = {10,20,30};
        int[] student2marks = {-50,-90,-20};
        int[] student3marks = {80,50,5};

        // attribute = length
        //System.out.println(student1marks.length);
        // maximum index (outbound) = 2
        // outbound = length - 1;
        int min = student2marks[0];
        for(int i = 0; i < student2marks.length ; i++){
            if(student2marks[i] < min){
                min = student2marks[i];
            }
        }
        System.out.println("Min Value : " + min);


//        for(int i = student1marks.length-1; i >= 0; i--){
//            System.out.println(student1marks[i]);
//        }





    // foreach loop
//        int sum = 0;
//        for( int mark : student1marks  ){
//           sum = sum + mark;
//        }
//        System.out.println("sum : " +sum);



        // System.out.println(student1marks[7]);
        // arrays use index


        // Array - collection of similar datatype values


    }
}
