package static_nonstatic_local_variable_same;

public class sample
{
    public static int a=10;
    public static void display()
    {
        int a=20;
        System.out.println(a);
        System.out.println(sample.a);
    }
    public static void main(String[]args)
{
    display();
}
}
