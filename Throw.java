import java.util.Scanner;
public class Throw {
    static void assignment(int cpa) {
        if(cpa < 5)
        {
            throw new IllegalArgumentException("Marks will be less");
        }
        else
        {
            System.out.println("Assignment Mark Granted");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        try {
            assignment(a);
        } 
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
