
package programming_standard_programs;
import java.util.Scanner;
public class Prime_Num_In_n_Fibonacci_terms {
    public static void main(String[] args) {
        Scanner r = new Scanner(System.in);
        System.out.println("enter a number to print the prime num in nth term of  fibonacci numbers ");
        int num = r.nextInt();
        int a = 0, b = 1, c = 0;
        int sum=0;
        for (int i = 1; i <= num; i++)
        {
            int count = 0;
            for (int j = 1; j <= c; j++)
            {
                if (c % j == 0)
                {
                    count++;
                }
            }
            if (count == 2)
            {
                //+ystem.out.println(c);
                sum = sum + c;
                //System.out.print(sum);
            }
            a=b;
            b=c;
            c=a+b;

        }
        System.out.println("Sum of the Prime numbers in febinosi series is : "+sum);
    }
}



