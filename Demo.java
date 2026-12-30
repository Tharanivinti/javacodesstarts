/**
 * Demo
 */
public class Demo {
    class Test{
        int a =10;
    }

    public static void main(String[] args) {
        System.out.println("Hello World");
        Test t1 = new Demo().new Test();
        System.out.println(t1.a);
    }
}