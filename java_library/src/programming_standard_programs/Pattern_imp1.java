package programming_standard_programs;
public class Pattern_imp1{
    public static void main(String[] args){
        int n=5;
        int i=1;
        int j;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print(i*j+" ");
            }
            System.out.println("");
        }
    }
}
