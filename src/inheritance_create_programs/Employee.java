package inheritance_create_programs;

public class Employee{
       int id;
       String empName;
    public  Employee(int id,String empName){
        this.id = id;
        this.empName = empName;
    }
    public void empDetails(){
        System.out.println("id:-"+id);
        System.out.println("empName:-"+empName);
    }
}
