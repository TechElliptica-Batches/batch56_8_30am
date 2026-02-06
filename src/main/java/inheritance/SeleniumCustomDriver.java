package inheritance;

public class SeleniumCustomDriver {
    public static void main(String[] args) {

        // sendkey
        // click

        // 1 - sendkey - vaibhav
        // 2 - click - button1
        // 3 - sendkey - xyz
        // 4 - click - button2
    // Run time polymorphism
    // ref = parent class - so that method of parent class will be visible
    // obj is child class - so that method of child class will be executed
        Browser br = new FirefoxBrowser();
        br.sendKey("Vaibhva");
        br.click();
        br.sendKey("Vaibhav1");
        br.click();
        //br.chromeClick();

        // abstract class - object not possible
        // abstract class - abstract and normal
    }
}
// Overriding is optional
// Overriding must be mandate
interface FastBrowser{
    void sendKey(String data);
}
interface Browser extends  FastBrowser{
    int i = 10; // public static final - constant
    void sendKey(String data);
    void click();
    void dragDrop();
}

// class and interface
// class implements interface
// class extends class
// interface extends interface

// abstract class = partial abstraction
// interface = full abstraction. , implements
// interface solve multiple inheritance, and one class can implements n number of interfaces
// interface - allmethods are abstarct

class ChromeBrowser implements Browser, FastBrowser{
    public void sendKey(String data){
        System.out.println("Chrome : " + data);
    }
    public void click(){
        System.out.println("Chrome : click");
    }
    public void dragDrop(){
        System.out.println("Chrome : click");
    }
    public void chromeClick(){
        System.out.println("Chrome custom method");
    }
}

class FirefoxBrowser implements Browser{
    public void sendKey(String data){
        System.out.println("Firefox : " + data);
    }
    public void click(){
        System.out.println("Firefox : click");
    }
    public void dragDrop(){
        System.out.println("Chrome : click");
    }
}



