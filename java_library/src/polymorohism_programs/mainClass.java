package polymorohism_programs;
abstract class shape{
    abstract public void getArea();

}
class circle extends shape {
    public  double pi = 3.14;
    public double radius;
public circle (double radius) {
    this.radius = radius;
}
@Override
    public void getArea() {
        double area = pi*radius*radius;
        System.out.println("area of the circle is :"+area);
    }
}
class rectangle extends shape{
    public int length;
    public double width;
    public rectangle(int length,double width){
        this.length=length;
        this.width=width;
    }
    @Override
    public void getArea(){
        double area=length*width;
        System.out.println("the area of the rectangle is:"+area);
    }
}
class triangle extends shape {
    public int base;
    public double height;

    public triangle(int base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    public void getArea() {
        double area = 0.5 * base * height;
        System.out.println("the area of the triangle is " + area);
    }
}
public class mainClass {
    public void printArea(shape rv){
        rv.getArea();
    }
    public static void main(String[] args) {
        mainClass mc=new mainClass();
        mc.printArea(new circle(3.5));
        mc.printArea(new rectangle(3,5.5));
        mc.printArea(new triangle(4,9.5));
    }
}
