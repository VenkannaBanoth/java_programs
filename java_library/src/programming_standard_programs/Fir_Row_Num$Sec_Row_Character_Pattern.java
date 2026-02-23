package programming_standard_programs;

public class Fir_Row_Num$Sec_Row_Character_Pattern {
    public static void main(String[] args) {
        int x=1;
        char ch='a';
        for(int i=1;i<=4;i++){
            for (int j=1;j<=4;j++){
                if(i==1||i==3){
                    System.out.print(x);
                    x++;
                }
                else{
                    System.out.print(ch);
                    ch++;
                }
            }
            System.out.println();
        }
    }
}
