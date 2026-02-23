package constructors_programs;
    class Person
    {
        int age;
        int height;
        String name;
        // No-argument constructor
        public Person() {
            System.out.println("Initialization using no-argument constructor");
            age = 15;
            height = 160;
            name = "Pradeep";
        }
        // Parameterized constructor
        public Person(int a, int h, String n) {
            System.out.println("Initialization using parameterized constructor");
            age = a;
            height = h;
            name = n;
        }
        void print() {
            System.out.println("age = "+age+", height = "+height+", name = "+name);
        }
        public static void main(String [] args) {
            Person p1 = new Person(); // invokes no-argument constructor
            p1.print();
            Person p2 = new Person(20,170,"Rahul"); // invokes parameterized constructor
            p2.print();
        }

    }

