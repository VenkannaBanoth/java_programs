package programming_standard_programs;

public class Non_Fibonacci_Series_In_Given_N_Terms {
    public static void main(String[] args) {
        int a=0,b=1,c=0,temp=c;
        for(int i=1;i<=10;i++){
            for(int j=temp+1;j<c;j++){
                System.out.println(i);
            }
            temp=c;
            a=b;
            b=c;
            c=a+b;
        }
    }
}
