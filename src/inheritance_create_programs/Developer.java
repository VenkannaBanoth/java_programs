package inheritance_create_programs;

public class Developer extends Employee{
    String language;
    public  Developer(int id,String empName,String language) {
       super(id,empName);
       this.language=language;
    }
    public void developerDetails(){
        empDetails();
        System.out.println("language:-"+language);
    }


    }
