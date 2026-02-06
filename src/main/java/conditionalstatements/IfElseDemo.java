package conditionalstatements;

import objects.AccessModifierDemo;

public class IfElseDemo {
    public static void main(String[] args) {

        //AccessModifierDemo.m1();

        //  Conditional Statement

        // based on age , adult or child ?
        // age <= 18 = child
        // 19 - 30 = Adult
        // 31 - 45 = Mature
        // 45      = old


        int age = 34;
        String ageGroup = "";
        if ( age <= 18 ){
            ageGroup  ="Child";
        }else if(age > 18 && age <= 35) {
            ageGroup = "Adult";
        }else if(age > 30 && age <= 45){
            ageGroup = "Mature";
        }else{
            ageGroup = "Old";
        }

        System.out.println(ageGroup);




        // Ternary operator   ? :
//        int age = 23;
//        String ageGroup = age<=18 ? "Child" : "Adult";
//        System.out.println(ageGroup);






    }
}
