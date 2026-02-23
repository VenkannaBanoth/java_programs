package mul_inh_pack2;
import mul_inh_pack1.A;
public class B extends A
{
    public void methodB()
    {
        System.out.println("iam non-static method belong to super class B and "+empName+" is super most class variable");
    }

}
