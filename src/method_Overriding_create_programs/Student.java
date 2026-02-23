package method_Overriding_create_programs;

public class Student extends Teacher{
    @Override
    public void teaching(int a){
        System.out.println("no.of students are interested"+a);
    }
    public void totalStudents(int a){
        System.out.println("total students are "+a);
    }

}
