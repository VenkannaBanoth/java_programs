package constructor_overloading_usage_programs;
import constructor_overloading_programs.Student;
public class mainClass
    {
        public static void main (String[]args)
        {
            Student S1 = new Student(420, "venkanna", 74.1, 89.8, 64.10);
            S1.studentDetails();
            Student S2 = new Student(204, "pandu", 70.0, 80.0, 90.0, 65.25);
            S2.studentDetails();
        }
    }
