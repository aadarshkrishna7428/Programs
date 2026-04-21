import java.util.Scanner;
public class Coins {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = a / 4;
        System.out.print(b);
        int c = a % 4;
        System.out.println(" " + c);
        sc.close();
    }    
}