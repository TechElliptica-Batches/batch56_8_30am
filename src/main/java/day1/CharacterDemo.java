package day1;

public class CharacterDemo {
    public static void main(String[] args) {
        // ASCII - Keyboard 1 byte
  // all ascii char are int
//        char aishwarya = 'a';
//        int i = aishwarya;
//        System.out.println(i);
//
//        int m = 110;
//        char k = (char)m;
//        System.out.println(k);

        // Unicode

        char ka = '\u0935';
        char matra = '\u0948';
        char bha = '\u092D';

        System.out.println("" + ka + matra + bha + ka);
    }
}
