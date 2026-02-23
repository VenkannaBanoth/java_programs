package stringclass;

public class StringName_CharAt {
    public static void main(String[] args) {
        String name="venky s/o Bhavsingh";
        for (int i=name.length()-1;i>=0;i--){
            //System.out.print(name.charAt(i));
            char ch=name.charAt(i);
            System.out.print(ch+"  ");
        }
    }
}
