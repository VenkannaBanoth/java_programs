package abstract_programs;
abstract class Ride{
    public void ridingCar(){
        System.out.println("Iam interested to ride the car");
    }
    abstract public void ridingBike();
    abstract public void ridingBicycle();
}
class Walk extends Ride{
    @Override
    public void ridingBike(){}
    @Override
    public void ridingBicycle(){}
}
 public class mainClass{
    public static void main(String[] args){
        Walk w1=new Walk();
        w1.ridingCar();
        w1.ridingBike();
        w1.ridingBicycle();

    }
}








