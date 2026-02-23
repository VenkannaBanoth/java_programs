public class Stringprogrammes {

    static String s1 = "sumanth";
    static String s2 = "venkanna";
    static String s3 = "sumanth";
    static void block(){

        System.out.println("block "+ s1);

    }


    public static void main(String[] args) {
//        String s1 = "sumanth";
//        String s2 = "venkanna";
//        String s3 = "sumanth";

        String st1 = new String("st1");
        String st2 = new String("st2");
        String st3 = new String("st1");

        System.out.println("String literal == comparision");
        System.out.println(s1 == s2); //false
        System.out.println(s1 == s3); //true

        System.out.println("String literal equals comparision");
        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));

        System.out.println("String literal hashcode");
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());

        System.out.println("String hashcode comparission");
        System.out.println(s1.hashCode() == s2.hashCode());
        System.out.println(s2.hashCode() == s3.hashCode());
        System.out.println(s3.hashCode() == s1.hashCode());

        System.out.println("String == comparision");
        System.out.println(st1 == st2);
        System.out.println(st1 == st3);

        System.out.println("String Object equals comparision");
        System.out.println(st1.equals(st2));
        System.out.println(st1.equals(st3));

        System.out.println("String Object Hashcode");
        System.out.println(st1.hashCode());
        System.out.println(st2.hashCode());
        System.out.println(st3.hashCode());

        System.out.println("String Object Hashcode Comparision");
        System.out.println(st1.hashCode() == st2.hashCode());
        System.out.println(st2.hashCode() == st3.hashCode());
        System.out.println(st3.hashCode() == st1.hashCode());

        System.out.println("String literal");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        block();
    }
}
