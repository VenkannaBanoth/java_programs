package inheritance_usage_programs;
import inheritance_create_programs.D;
public class InheritanceMainClass1
{
    public static void main(String[] args)
    {
        System.out.println("main starts..");
      D d1=new D();
      d1.c1method();
      d1.c2method();
        System.out.println("main ends..");
    }
}
