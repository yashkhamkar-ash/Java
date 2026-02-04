import java.util.*;
abstract class Pcu{
    abstract void method3();
    void method4(){
        System.out.println("We are in method4");
    }
}
public class Main {
    public static void main(String[] args){
        B b=new B();
        b.method1();
        b.method2();
        C c=new C();
        c.method3();
        Pcu p=new C();
        p.method3();
        p.method4(); 

    }

}
class A{
    int a=2,b=6;
    void method1(){
        System.out.println("We are in Parent class");

    }
}
class B extends A{
    void method2(){
        System.out.println("We are in child class");
    }
}
class C extends Pcu{
    void method3(){
        System.out.println("We are in C child class");
    }
}
