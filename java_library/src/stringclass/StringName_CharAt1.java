package stringclass;

public class StringName_CharAt1 {
    public static void main(String[] args) {
        String name="my name is Venkanna Nayak";
        for (int i=0;i<=name.length()-1;i++){
            char ch= name.charAt(i);
            System.out.print(ch+" ");
        }
    }
}
