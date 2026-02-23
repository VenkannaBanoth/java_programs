package stringclass;

public class ReverseString_WithOut_Change_Position1 {
    public static void main(String[] args) {
        String str=" strings arrays programming java core java advance java";
        String[] strArray=str.split(" ");
        for(int i=0;i<strArray.length;i++) {
            String subStr=strArray[i];
            String strRev=" ";
            for(int j=subStr.length()-1;j>=0;j--) {
                char ch =subStr.charAt(j);
                strRev=strRev+ch;
            }
            System.out.print(strRev+" ");
        }
    }
}
