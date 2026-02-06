package day1;

public class DataTypeDemo2 {
    public static void main(String[] args) {

//        short s1 = 32767;
//        int i1 = 214748364;
        // byte = 1 byte , short = 2 bytes, int = 4 bytes, long - 8 bytes
        // type conversion
        byte b1 = 120;
        short c1 = b1;

        short d1 = 180;   // 2 byte
        byte h1 = (byte)d1;     // 1 byte
        System.out.println(h1);
        // 00101100
        // 10110100  - negative
        //  0110100
        //  1001011  - 75 + 1 = -76   , one-complement

    }
}
