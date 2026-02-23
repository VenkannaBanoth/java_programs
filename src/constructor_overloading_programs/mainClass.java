package constructor_overloading_programs;
public class mainClass
{
    public static void main(String[] args)
    {
        System.out.println("test method execution starts....");
        Test intValue = new Test(10);
        Test double$intValue = new Test(12.5,99);
        Test booleanValue = new Test(true);
        System.out.println("test class execution ends...");
    }

}
