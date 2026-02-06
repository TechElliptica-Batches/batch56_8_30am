package operator;

public class UnaryOperatorDemo {
    public static void main(String[] args) {
        // unary operator  = always need 1 operand
        // + , - , ++ , -- , ! , ~ (one complement)
        // NOT Operator
        // flag purpose
        // ++ , --
        // ~ = add value 1 and then reverse the sign

        int i = -5;

        System.out.println(~i);
        // pre increment   - first increase then assignment  ++i
        // post increment  - first assignment then increase  i++
        int j = i++ + ++i + ++i + i++ + ++i + i++ ;
        //      5   +   7 +  8  + 8  +   10 + 10

        System.out.println("i => " + i);
        System.out.println("j => " + j);

        i = i + 3;

        i += 3;
        i -= 3;
        i *= 3;
        i /= 3;
        i %= 3;

    }
}
