package upcasting_downcasting_programs;

interface Demo2{
    void test();
}
class sample implements Demo2{
    public void test(){
        System.out.println("this is test method");
    }
    public void ownmethod(){
        System.out.println("own method");
    }
}
public class mainClass2 {
    public static void main(String[] args) {
        Demo2 s1= new sample();
        s1.test();
        sample b=(sample)s1;
        b.test();
        b.ownmethod();

    }
}
