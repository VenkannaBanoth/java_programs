package inheritance_usage_programs;
import inheritance_create_programs.Developer;
import inheritance_create_programs.TestEngineer;

public class mainClass{
    public static void main(String[] args){
        System.out.println("main starts............");
        Developer d1=new Developer(01,"Dad","life");
        d1.developerDetails();
        System.out.println("main ends.............");
        System.out.println();
        System.out.println("main starts.............");
        TestEngineer t1=new TestEngineer(420,"Me","courage");
        t1.testEngineerDetails();
        System.out.println("main ends..........");

    }
}
