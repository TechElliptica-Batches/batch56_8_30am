package objects;

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Vaibhav");

        System.out.println(s1.getName());
    }
}
// POJO - plain old java object

class Student{
    private String name;
    // Setter and getter method
    // Encapsulate
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
