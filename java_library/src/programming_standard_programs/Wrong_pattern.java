package programming_standard_programs;
public class Wrong_pattern {
    public static void main(String[] args) {
        char ch='a';
        for(int i=1;i<=5;i++){
            for (int j=5;j>=1;j--){
                if(i==j||i+j==5+1&&i==j){
                    System.out.print(ch);
                    ch++;
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
