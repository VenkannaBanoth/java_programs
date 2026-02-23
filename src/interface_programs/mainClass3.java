package interface_programs;
interface Pandu{
    void eat();
}
interface Pandu1 extends Pandu{
}
interface Pandu2 extends Pandu1{
}
class OwnerPandu implements Pandu2 {
    public void eat() {
        System.out.println("pandu is eating");
    }
}
class OwnerPandu1 implements Pandu1 {
    public void eat() {
        System.out.println("pandu is  not eating");
    }
}
public class mainClass3 {
    public static void main(String[] args) {
        OwnerPandu OV1=new OwnerPandu();
        OwnerPandu1 OV2=new OwnerPandu1();
        OV1.eat();
        OV2.eat();
    }
}
