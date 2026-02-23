package method_Overriding_create_programs;

public class C extends A {
    @Override
    public void method1() {
        System.out.println("it is belongs to super most class and overriding in subclass C ");
    }
    public void method2(String name) {
            System.out.println("it is belongs to super class and overriding in subclass C "+name);

        }

    }

