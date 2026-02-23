package constructor_overloading_programs;
public class Student
{
    public int studentId;
    public String studentName;
    public double studentTenth;
    public double studentInter;
    public double studentDegree;
    public double studentMasters;

    public  Student (int studentId,String studentName,double studentTenth,double studentInter,double studentDegree)
    {
        this.studentId=studentId;
        this.studentName=studentName;
        this.studentTenth=studentTenth;
        this.studentInter=studentInter;
        this.studentDegree=studentDegree;
    }
 public  Student (int studentId,String studentName,double studentTenth,double studentInter,double studentDegree,double studentMasters)
        {
           /* this.studentId=studentId;
            this.studentName=studentName;
            this.studentTenth=studentTenth;
            this.studentInter=studentInter;
            this.studentDegree=studentDegree;
            */
            this(studentId,studentName,studentTenth,studentInter,studentDegree);
            this.studentMasters=studentMasters;
        }
   public void studentDetails()
   {
       System.out.println("student details starts...");
       System.out.println("studentId :-"+ studentId);
       System.out.println("studentName:-"+ studentName);
       System.out.println("studentTenth:-"+ studentTenth+"%");
       System.out.println("studentInter:-"+ studentInter+"%");
       System.out.println("studentDegree:-"+ studentDegree+"%");
       if(studentMasters!=0.0)
       {
           System.out.println("studentMaster"+studentMasters+"%");
       }
       System.out.println("student details ends.....");
       System.out.println();
   }
}
