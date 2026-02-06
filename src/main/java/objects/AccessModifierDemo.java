package objects;

public class AccessModifierDemo {
    public static void main(String[] args) {
        // visibility

//        method, and variable - public, protected, default and private
        // class - public and default

        // public  - i am visible everywhere
        // default - within package
        // private - within class
        // AccessModifierDemo.m1();
    }

    private static void m1(){
        System.out.println("hello");
    }
}
