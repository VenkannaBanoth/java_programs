package interface_programs;

import constructor_overloading_programs.Test;

interface test{
     void sample();
}
interface Test1{
    void sample1();
    void Sample2();
}
interface Demo2 extends test,Test1  {
}
abstract class mainCLass4 implements Demo2 {
    public static void main(String[] args) {
        Demo2 d1 =new Demo2() {
            @Override
            public void sample1() {

            }

            @Override
            public void Sample2() {

            }

            @Override
            public void sample() {

            }
        };
    }
}
