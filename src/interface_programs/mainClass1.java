package interface_programs;
  interface Employee{
     void work();
}
class Demo1 implements Employee{
      public void work(){
          System.out.println("work method completed");
      }
  }
public class mainClass1 {
    public static void main(String[] args) {
        Demo1 D1=new Demo1();
        D1.work();
    }

}
