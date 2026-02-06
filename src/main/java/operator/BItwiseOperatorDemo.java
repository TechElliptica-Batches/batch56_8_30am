package operator;

public class BItwiseOperatorDemo {
    public static void main(String[] args) {
        // condition
        // Student Food distribution camp
        // marks >= 90% and class >= 8 = Pizza
        // marks >= 90% and class < 8  = Sandwich
        // marks < 90   and class >= 8 = Poha
        // marks < 90   and class < 8 = upma

        int marks = 85;
        int standard = 10;
        System.out.println((marks >= 90) | (standard >= 8));

        // Bitwise operator always check both condition
        // Logical Operator
        // AND
        // true && true = true
        // true && false = false
        // false && true = false
        // false && false = false

        // OR |
        // true | true = true
        // true | false = true
        // false | true = true
        // false | false = false


        // amazon
        // 4 rounds = 1 hour = 4 hours
        // round1 + round2 + round3 +  round4



    }
}
