package objects;

public class BlocksAndMemorySequence {
    public static void main(String[] args) {



    }
}

class Car{

// country variable
// showMeCountry()
// name variable
// showMeName()

    // local variable must be initialize in order use in any method

    String name;
    String age;
    static String country;
// this - instance / object
    void showMeName(){

        //AccessModifierDemo.m1();


        String country ;  // local variable
        String name ;     // local variable , this

        System.out.println(age);
        System.out.println(this.age);

        System.out.println(this.name);
        // System.out.println(Employee.country);
        showMeCountry();
    }
    // shadowing the variables

    static void showMeCountry(){
        //System.out.println(name);
        System.out.println(country);
        //showMeName();
    }
// static method only allow static variables directly
// non-static method allow static and non-static variables directly


}

