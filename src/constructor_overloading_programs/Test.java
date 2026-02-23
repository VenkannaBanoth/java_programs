package constructor_overloading_programs;

public class Test
{
    public Test(int i)
    {
        System.out.println("execute test constructor with int arg i :"+i);
    }
    public Test(double i,int j)
    {
        System.out.println("execute test constructor with  int arg i :"+i);
        System.out.println("execute test constructor with double  arg j :"+j);
    }
    public Test(boolean k)
    {
        System.out.println("execute test constructor with boolean arg k :"+k);
    }

}
