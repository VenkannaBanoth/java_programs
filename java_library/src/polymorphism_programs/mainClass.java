package polymorphism_programs;
class Test{
    void show(int a){
        System.out.println("10");
    }

    void   show(int a,String b){
        System.out.println("20");

    }

}
public class mainClass {
    public static void main(String[] args) {
       Test t1=new Test();
       t1.show(10,"fgyjfg");
    }

}
