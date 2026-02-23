package static_nonstatic_local_variable_same;

public class sample2
{
    public static String   a="250";
    public static void salary(String a)
    {
        System.out.println(a);
        System.out.println(sample2.a);
    }

    public static void main(String[] args)
    {
        salary("250000");
    }
}
