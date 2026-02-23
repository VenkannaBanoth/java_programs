package method_Overriding_create_programs;

public class Demo extends Sample{
    @Override
    public void move(){
        System.out.println("walk x++ distance");
    }
    public void walk(){
        System.out.println("walk y direction");
    }

}
