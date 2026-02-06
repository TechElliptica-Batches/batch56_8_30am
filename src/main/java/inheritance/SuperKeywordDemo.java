package inheritance;

public class SuperKeywordDemo {
    public static void main(String[] args) {
        K2 k2 = new K2();
        k2.m2();
    }

}

class K0{
    public void m1(){
        System.out.println("K0-m1");
    }
}

class K1 extends K0{
    public void m1(){
        System.out.println("K1-m1");
    }
}

class K2 extends K1{
    public void m1(){
        System.out.println("K2-m1");
    }
    public void m2(){
        super.m1();
    }
}
// this - on same instace
// super - only exact parent