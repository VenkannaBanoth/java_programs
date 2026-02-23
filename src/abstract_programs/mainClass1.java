package abstract_programs;
abstract class P{
    abstract public void watch();
    abstract public void change();
}
abstract class  Q extends P{
    public void watch(){
        System.out.println("watch football match");
    }
}
class R extends Q{
    public void change(){
        System.out.println("watch cricket match");
    }
}
public class mainClass1 {
    public static void main(String[] args) {
        R r1=new R();
        r1.change();
        r1.watch();
    }
}
