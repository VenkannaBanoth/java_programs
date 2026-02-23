package stringclass;

public class Reverse_String {

    public static void main(String[] args)
    {
        String str="1221";
        String rev="";
        for (int i=str.length()-1;i>0;i--)
        {
            rev=rev+str.charAt(i);
        }
        if (str.equals(rev))
        {
            System.out.println("given string is a palindrome ");
        }
        else
        {
            System.out.println("given string is not a palindrome ");
        }
    }
}
