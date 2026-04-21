class A {
    void m1()
    {
        System.out.println("Java");
    }
}
class B extends A {
    void m2()
    {
        System.out.println("Program");
    }
}
class Single {
    public static void main(String[] args) {
        B b1 = new B();
        b1.m1();
        b1.m2();
    }
}