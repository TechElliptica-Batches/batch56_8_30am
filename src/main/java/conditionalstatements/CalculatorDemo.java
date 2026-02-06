package conditionalstatements;

public class CalculatorDemo {
    public static void main(String[] args) {
        Calculator.print();
        Calculator.add(10,30);
        int result  = Calculator.add(10,30,56);
        System.out.println(result);
// Method Overloading - polymorphism - Compile time
        double result2 = Calculator.add(12.4,56.9);
        System.out.println(result2);
    }
}
// return type - not depend
// Signature -  name + parameter type

/**
 * this is my Calculator class to check all calculation
 */
class Calculator{

  static void print(){
      System.out.println("Hello ! Welcome to my Calculator");
  }

    /**
     *  add method will sum 2 values which is provided as param.  <BR/>
     *  Author of this method is <b>Vaibhav Singh<b/>
     * @param a
     * @param b
     * @return
     */
  static int add(int a, int b){
        int c = a + b;
        return c;
  }
    static int add(int a, int b, int c){
        int d = a + b +c;
        return d;
    }

  static double add(double a, double b){
      double c = a + b;
      return c;
  }


    static int minus(int a, int b){
        int c = a - b;
        return c;
    }

}
