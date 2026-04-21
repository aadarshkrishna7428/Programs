class Vimal {
    int k, s;

    Vimal(int v, int g)
    {
        k = v;
        s = g;
    }
    Vimal inc()
    {
        Vimal y1 = new Vimal(k + 2, s + 3);
        return y1;
    }
}
public class Ro {
    public static void main(String[] args) {
        Vimal a1 = new Vimal(2, 4);
        Vimal a2;
        a2 = a1.inc();
        System.out.println(a1.k + a1.s);
        System.out.println(a2.k + a2.s);
    }
}