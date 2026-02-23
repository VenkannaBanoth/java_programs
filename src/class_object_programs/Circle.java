package class_object_programs;

public class Circle
   {
    public int r;
    public static double pi = 3.14;
    public Circle(int c)
    {
      r=c;
    }
    public void getArea()
    {
        double area=pi*r*r;
        System.out.println("Area of circle is :"+area);
    }
}


