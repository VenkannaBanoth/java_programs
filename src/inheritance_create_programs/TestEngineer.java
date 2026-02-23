package inheritance_create_programs;

public class TestEngineer extends Employee{
    String typeOfTesting;
    public TestEngineer(int id,String empName,String typeOfTesting){
        super(id,empName);
        this.typeOfTesting=typeOfTesting;
    }
    public void testEngineerDetails(){
        empDetails();
        System.out.println("language :-"+typeOfTesting);
    }
}
