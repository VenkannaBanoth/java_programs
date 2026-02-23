package programming_standard_programs;
public class Pattern {
    public static void main(String[] args) {
        char ch='a';
        char temp=ch;
        for(int i=1;i<=5;i++)
        {
            for(int j=5;j>=1;j--)
            {
                if(j>=i)
                {
                    System.out.print(ch+" ");
                    ch++;
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
            ch=temp;
        }
    }
}
