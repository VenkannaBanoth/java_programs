package interface_programs;
interface sample{
    void m1();
}
interface sample1 {
    void m1();
}
interface sample2 extends sample,sample1{
  void m1();
}
class RunSamples implements sample2{
   public void m1(){
        System.out.println("iam implementing all 3 m1 methods ");
    }
}
public class mainClass5 {
    public static void main(String[] args) {
        RunSamples r1= new RunSamples();
        r1.m1();
    }
}
