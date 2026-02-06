package inheritance;

public class InheritanceTypeDemo {
    public static void main(String[] args) {
        // Single Level Inheritance
        // Multi level Inheritance
        // Hierarchal inheritance

        // Cyclic inheritance
        // Multiple Inheritance - Ambiguity

    }
}

interface A{
    public void m1();
}

interface B{
    public void m1();
}
class C implements A, B{
    public void m1(){
        System.out.println();
    }
}
