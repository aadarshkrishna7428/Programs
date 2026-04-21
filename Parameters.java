class Add {
    int m;
    int n;

    Add(int x, int y)
    {
        m = x;
        n = y;
    }
    void sum(Add A1)
    {
        int sum1 = A1.m + A1.n;
        System.out.println("Sum of m and n: " + sum1);
    }
}
public class Parameters {
    public static void main(String[] args) {
        Add A = new Add(5, 8);
        A.sum(A);
    }
}