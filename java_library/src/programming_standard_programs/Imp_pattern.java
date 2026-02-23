package programming_standard_programs;

public class Imp_pattern {
    public static void main(String[] args) {
        int x=11;
        int temp=x;
        for(int i=1;i<=4;i++){
            for(int j=4;j>i;j--){
                if(j>=i) {
                    System.out.print(x + " ");
x=x+3;
                    x=temp;
                    temp=x+4;

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
