package objects;

public class Employee34 {
    public static void main(String[] args) {

        //  new    -  RAM - JVM  (instantiation)
        //  Intern() - Constructor

        // Every class has a default constructor
        // 1 - They has same name as class name
        // 2 - constructor dont have any return type
//        i1.name = "Vaibhav";
//        i1.technology = "Java";
        Intern i1 = new Intern("Vaibhav", "Java");
    }
}


class Intern{
    String name;
    String technology;

    Intern(){
        System.out.println("Hello How  r u");
    }

    Intern(String name, String technology){
        this.name = name;
        this.technology = technology;
    }



}