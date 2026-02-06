package objects;

public class HumanDemo {
    public static void main(String[] args) {
        Human.country = "Bharat";
        Human.showCountry();

//        Human h1 = new Human();
//        h1.name = "Abhishek";
//        h1.age = 20;
//        Human h2 = new Human();
//        h2.name = "Dhairysheel";
//        h2.age = 30;
//        h1.speak("Hello! How r u");
//        h2.speak("Hey Abhishek. I am good.");


// How do we access static variable - class name . variable name

    }
}
class Human{

    int i = variable2;
    static int variable2 = 10;

    String name;
    int age = 10;
    static String country ="India"; // constant

// cannot change my value
    void speak(String content){
        System.out.println(name + "["+country+"]" +" : " + content);
    }

    static void showCountry(){
        System.out.println("Your country is " + country);
    }
}