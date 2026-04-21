public class A {
    int b = 5;
    A()
    {
        b++;
    }
    public static void main(String[] args) {
        A a1 = new A();
        A a2 = new A();
        System.out.println(a1.b);
    }
}
