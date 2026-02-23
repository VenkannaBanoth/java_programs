package static_nonstatic_local_variable_same;

public class sample3
{
    public String s="venkanna";
    public void  name(String s)
    {
        System.out.println(this.s);
        System.out.println(s);
       // System.out.println(this.s);
    }

    public static void main(String[] args)
    {
        sample3 s1=new sample3();
        s1.name("venkanna banoth");
    }
}
