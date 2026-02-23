package method_Overriding_usage_programs;
import method_Overriding_create_programs.Coach;
import method_Overriding_create_programs.Runner1;
import method_Overriding_create_programs.Runner2;
import method_Overriding_create_programs.Runner3;

public class mainClass3 {
    public static void main(String[] args) {
     Runner1 R1=new Runner1();
     R1.run();
     Runner2 R2=new Runner2();
     R2.method3();
     Runner3 R3=new Runner3();
     R3.run();
    }
}
