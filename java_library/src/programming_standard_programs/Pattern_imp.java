package programming_standard_programs;

public class Pattern_imp {
    public static void main(String[] args)
    {
        for(int i=1;i<=6;i++)
        {
            int no=i;
            for(int j=6;j>=i;j--)
            {
                System.out.print(no+" ");
                    no=no+j;
            }
            System.out.println();

        }
    }
}


