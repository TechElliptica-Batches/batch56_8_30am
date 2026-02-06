package inheritance;

import java.util.ArrayList;

public class ObjectClassOverridingDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Vaibhav";
        s1.age = 34;

    }
}

class Student{
    String name ;
    int age;

    @Override
    public String toString() {
        String objectStr = "Name : " + name + ", age : "  +age;
        return objectStr;
    }
}
