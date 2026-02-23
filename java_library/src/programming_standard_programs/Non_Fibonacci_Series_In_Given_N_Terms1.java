package programming_standard_programs;
import java.io.*;
public class Non_Fibonacci_Series_In_Given_N_Terms1 {
}
// Java program to find
// n'th Fibonacci number
class GFG
{
    // Returns n'th Non-
    // Fibonacci number
    static int nonFibonacci(int n)
    {
        // curr is to keep track of
        // current fibonacci number,
        // prev is previous, prevPrev
        // is previous of previous.
        int prevPrev = 1, prev = 2, curr = 3;

        // While count of non-fibonacci
        // numbers doesn't become
        // negative or zero
        while (n > 0)
        {
            // Simple Fibonacci number logic
            prevPrev = prev;
            prev = curr;
            curr = prevPrev + prev;

            // (curr - prev - 1) is count
            // of non-Fibonacci numbers
            // between curr and prev.
            n = n - (curr - prev - 1);
        }

        // n might be negative now. Make
        // sure it becomes positive by
        // removing last added gap.
        n = n + (curr - prev - 1);

        // n must be now positive and less
        // than or equal to gap between
        // current and previous, i.e.,
        // (curr - prev - 1);

        // Now add the positive n to
        // previous Fibonacci number
        // to find the n'th non-fibonacci.
        return prev + n;
    }

    // Driver Code
    public static void main (String args[])
    {
        System.out.println(nonFibonacci(5));
    }
}

// This code is contributed by aj_36