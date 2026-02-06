package inheritance;

public class Test1 {
    public static void main(String[] args) {

    }
}

// Relationship
// X = parent, super
// Y = child , sub
// Rules of inheritance

// 1 - unidirectional
// 2 - private method dont inherit
// 3 - final class dont allow inheritance
// 4 - type of inheritance
//
class X{
    public void m1(){

    }
}

class Y extends X{
    public void m2(){
        m1();

    // IS-A Relationship - Inheritance


//        X a1 = new X();
//        a1.m1();
        // Y class HAS-A X class object - HAS-A Relationship

    }
}

