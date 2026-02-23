package interface_programs;
interface Sample{
     void test();
}
class Demo implements Sample{
    public void test(){
        System.out.println("test is completed");
    }
}
public class mainClass {
    public static void main(String[] args) {
        Demo d1=new Demo();
        d1.test();
    }

}
