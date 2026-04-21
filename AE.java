import java.util.Scanner;
public class AE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int[] b = new int[5];
            for(int i = 0; i < 5; i++)
            {
                b[i] = sc.nextInt();
            }
            System.out.println(b[5]);
        } 
        catch(ArrayIndexOutOfBoundsException e1)
        {
            System.out.println("Undefined Array");
        }
        finally {
            System.out.println("Program Ends");
        }
    }
}