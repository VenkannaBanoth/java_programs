package constructor_overloading_programs;

public class mainClass1
{
    public static void main(String[] args)
    {
        Box b1=new Box(15.0,20.0);
        Box b11=new Box(16.0,17.0);
        Box b12=new Box(20.0,25.0);
        Box b2=new Box(30.5,32.5,42.5);
        Box b21=new Box(10.0,11.0,12.0);
        Box b22=new Box(12.0,13.0,14.0);
        b1.boxDetails();
        b11.boxDetails();
        b12.boxDetails();
        b2.boxDetails();
        b21.boxDetails();
        b22.boxDetails();

    }
}
