package static_nonstatic_local_variable_same;

public class sample1
{
    public int k=19;
    public void result()
    {
        int k=56;
        System.out.println(k);
        System.out.println(this.k);
    }
    public static void main(String[]args)
    {
        sample1 rv1=new sample1();
        rv1.result();


    }
}
