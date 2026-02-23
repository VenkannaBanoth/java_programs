/*a.wap for box
b. length,width,height called dimensions
c.there are two types of boxes
   A.2-D
   B.3-D
d.crt a method to display dimensions of the  box
e.crt a main class in another package

date 09-09-2022
topic name is "COCREAT FOREST"
 */
package constructor_overloading_programs;

public class Box{
    public double length;
    public double width;
    public double height;
    public Box (double  length,double width){
        this.length=length;// code ripetation
        this.width=width;// code ripetation
    }
    public Box (double  length,double width, double height){
        //this.length=length;// code repeatation
       // this.width=width;// code repeatation
        this(length,width);//known as call to this statement
        this.height=height;
    }
    // code repeatation:TO AVOID THIS WE GO CONSTRUCTOR CHAINING
    public void boxDetails(){
        System.out.println("box details starts...");
        System.out.println("length:-"+length);
        System.out.println("width:-"+width);
        if(height!=0.0){
            System.out.println("height"+height);
        }
        System.out.println(" box details ends..");
        System.out.println();
    }
}
