package inheritance;

public class MethodOverriding {
    public static void main(String[] args) {
        A2 a2 = new A2();
        a2.m1();
        // Object class
    }
}
// Method overriding = updating the legacy
// Rules
// 1 - final method cannot override
// 2 - access modifier rule - child cannot reduce the visibility
//  public > protected > default > private
// 3 - private -> cannot be overridden
// 4 - return type rule -
// Object class
class A1{
   public Object m1(){
        System.out.println("I am cricketer");
        return 0;
    }
}

class A2 extends A1{
    public Integer m1(){
        System.out.println("I am a footballer");
        return 0;
    }
}

class N1{ }
class N2 extends N1{}
class N3 extends N2{}